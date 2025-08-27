package com.wizjobs.aipoc.service.useCase;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wizjobs.aipoc.mapper.UseCaseParamMapper;
import com.wizjobs.aipoc.repository.UseCaseParamRepository;
import com.wizjobs.aipoc.dto.OpenAiQuestionResponseDto;
import com.wizjobs.aipoc.dto.OpenAiResponsesRequestDto;
import com.wizjobs.aipoc.dto.OpenAiSavedFileResponseDto;
import com.wizjobs.aipoc.dto.UseCaseParamDto;
import com.wizjobs.aipoc.dto.UseCaseRequestDto;
import com.wizjobs.aipoc.dto.UseCaseResponseDto;
import com.wizjobs.aipoc.entity.AiModelConfig;
import com.wizjobs.aipoc.entity.Candidate;
import com.wizjobs.aipoc.entity.File;
import com.wizjobs.aipoc.entity.Group;
import com.wizjobs.aipoc.entity.UseCase;
import com.wizjobs.aipoc.entity.UseCaseParam;
import com.wizjobs.aipoc.exception.NotFoundException;
import com.wizjobs.aipoc.mapper.UseCaseMapper;
import com.wizjobs.aipoc.repository.AiModelConfigRepository;
import com.wizjobs.aipoc.repository.CandidateRepository;
import com.wizjobs.aipoc.repository.FileRepository;
import com.wizjobs.aipoc.repository.GroupRepository;
import com.wizjobs.aipoc.repository.UseCaseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UseCaseServiceImpl implements UseCaseService {

	private final WebClient webClient;
	private final ObjectMapper objectMapper;
	private final UseCaseMapper useCaseMapper;
	private final UseCaseParamMapper useCaseParamMapper;
	private final FileRepository fileRepository;
	private final GroupRepository groupRepository;
	private final UseCaseRepository useCaseRepository;
	private final CandidateRepository candidateRepository;
	private final AiModelConfigRepository aiModelConfigRepository;
	private final UseCaseParamRepository useCaseParamRepository;

	@Override
	@Transactional
	public UseCaseResponseDto create(UseCaseRequestDto dto) {
		final String normalizedName = dto.getName().trim().replaceAll("\\s+", " ");
		Group group = groupRepository.findById(dto.getGroupId())
									 .orElseThrow(() -> new NotFoundException("Group not found"));
		UseCase useCase = useCaseMapper.toEntity(dto);
		useCase.setGroup(group);
		useCase.setName(normalizedName);
		return useCaseMapper.toDto(useCaseRepository.save(useCase));
	}

	public Page<UseCaseResponseDto> findAll(Pageable pageable) {
		return useCaseRepository.findAll(pageable).map(useCaseMapper::toDto);

	}

	@Transactional
	public UseCaseResponseDto updateUseCase(Long id, UseCaseRequestDto dto) {
		UseCase entity = useCaseRepository.findById(id)
										  .orElseThrow(() -> new NotFoundException("Use case not found with id " + id));
		useCaseMapper.partialUpdate(dto, entity);
		return useCaseMapper.toDto(useCaseRepository.save(entity));
	}

	@Override
	public OpenAiSavedFileResponseDto execUseCase(Long useCaseId, Integer candidateId, MultipartFile file) {
		validatePdf(file);
		MultipartBodyBuilder mbb = new MultipartBodyBuilder();
		mbb.part("file", file.getResource())
		   .filename(Objects.requireNonNull(file.getOriginalFilename()))
		   .contentType(MediaType.APPLICATION_PDF);
		mbb.part("purpose", "user_data");

		OpenAiSavedFileResponseDto resp = webClient.post()
												   .uri("/files")
												   .contentType(MediaType.MULTIPART_FORM_DATA)
												   .bodyValue(mbb.build())
												   .retrieve()
												   .bodyToMono(OpenAiSavedFileResponseDto.class)
												   .onErrorResume(e -> Mono.error(new IllegalStateException(
														   "OpenAI upload failed: " + e.getMessage(),
														   e)))
												   .block();
		System.out.println("OpenAI resp: " + resp);

		if (resp == null || resp.getId() == null) {
			throw new IllegalStateException("OpenAI returned empty id");
		}

		Candidate candidate = candidateRepository.findById(candidateId)
												 .orElseThrow(() -> new NotFoundException(
														 "Candidate not found with id: " + candidateId));
		File entity = File.builder()
						  .candidate(candidate)
						  .originalFilename(file.getOriginalFilename())
						  .openAiFileId(resp.getId())
						  .build();

		fileRepository.save(entity);

		// 👇 Fetch use case config now
		AiModelConfig useCaseConfig = aiModelConfigRepository.findByUseCaseId(useCaseId);

		System.out.println("UseCase config JSON: " + useCaseConfig.getConfig());

		try {
			// Deserialize JSON template into your DTO
			OpenAiResponsesRequestDto baseReq = objectMapper.treeToValue(useCaseConfig.getConfig(),
																		 OpenAiResponsesRequestDto.class);

			if (baseReq.getInput() == null || baseReq.getInput().isEmpty()) {
				throw new IllegalStateException("ai-config must contain a non-empty 'input' array");
			}

			var firstMsg = baseReq.getInput().getFirst();
			System.out.println("First Msg: " + firstMsg);
			// Append the uploaded file id as a new content item
			var updatedMsg = firstMsg.toBuilder().content(firstMsg.getContent())                     // keep existing
									 .content(Collections.singletonList(OpenAiResponsesRequestDto.Message.Content.inputFile(
											 resp.getId()))).build();
			System.out.println("Updated Message: " + updatedMsg);
			// Build the final request
			OpenAiResponsesRequestDto finalReq = baseReq.toBuilder().input(java.util.List.of(updatedMsg)).build();

			System.out.println("Final request: " + finalReq);
			OpenAiQuestionResponseDto aiResponse = webClient.post()
															.uri("/responses")
															.contentType(MediaType.APPLICATION_JSON)
															.bodyValue(finalReq)
															.retrieve()
															.bodyToMono(OpenAiQuestionResponseDto.class)
															.block();
			String outputText = aiResponse.getOutput().getFirst().getContent().getFirst().getText();
			System.out.println("AI output: " + outputText);

		} catch (Exception ex) {
			throw new IllegalStateException("Invalid ai-config JSON for useCaseId: " + useCaseId, ex);
		}

		return resp;
	}

	private void validatePdf(MultipartFile f) {
		String name = f.getOriginalFilename() == null ? "" : f.getOriginalFilename().toLowerCase();
		String ct = f.getContentType() == null ? "" : f.getContentType().toLowerCase();
		if (!(ct.equals("application/pdf") || name.endsWith(".pdf"))) {
			throw new IllegalArgumentException("Only PDF files are allowed");
		}
		if (f.getSize() > 32L * 1024 * 1024) {
			throw new IllegalArgumentException("File must be <= 32MB");
		}
	}

	@Override
	public UseCaseParamDto findByUseCaseId(Long useCaseId) {
		UseCaseParam useCaseParam = useCaseParamRepository.findByUseCaseId(useCaseId);
		return useCaseParamMapper.toDto(useCaseParam);
	}

	@Override
	public UseCaseParamDto updateUseCaseParam(Long useCaseId, UseCaseParamDto useCaseParamDto) {
		UseCaseParam useCaseParam = useCaseParamRepository.findByUseCaseId(useCaseId);
		useCaseParamMapper.partialUpdate(useCaseParamDto, useCaseParam);
		return useCaseParamMapper.toDto(useCaseParamRepository.save(useCaseParam));
	}

	@Override
	public UseCaseParamDto createUseCaseParam(Long useCaseId, UseCaseParamDto useCaseParamDto) {
		UseCase useCase = useCaseRepository.findById(useCaseId)
										   .orElseThrow(() -> new NotFoundException(
												   "UseCase not found with id: " + useCaseId));

		UseCaseParam useCaseParam = useCaseParamMapper.toEntity(useCaseParamDto);
		useCaseParam.setUseCase(useCase);
		return useCaseParamMapper.toDto(useCaseParamRepository.save(useCaseParam));
	}
}