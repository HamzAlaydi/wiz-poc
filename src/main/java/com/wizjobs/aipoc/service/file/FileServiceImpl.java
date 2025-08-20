package com.wizjobs.aipoc.service.file;

import com.wizjobs.aipoc.dto.FileDto;
import com.wizjobs.aipoc.dto.OpenAiSavedFileResponseDto;
import com.wizjobs.aipoc.dto.OpenAiResponsesRequestDto;
import com.wizjobs.aipoc.dto.UploadResultDto;
import com.wizjobs.aipoc.entity.Candidate;
import com.wizjobs.aipoc.entity.File;
import com.wizjobs.aipoc.mapper.FileMapper;
import com.wizjobs.aipoc.repository.CandidateRepository;
import com.wizjobs.aipoc.repository.FileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

	private final WebClient webClient;
	private final CandidateRepository candidateRepo;
	private final FileRepository fileRepo;

	public UploadResultDto uploadAndSave(Integer candidateId, List<MultipartFile> files) {
		files.forEach(f -> {
			String name = f.getOriginalFilename() == null ? "" : f.getOriginalFilename().toLowerCase();
			String ct = f.getContentType() == null ? "" : f.getContentType().toLowerCase();
			if (!(ct.equals("application/pdf") || name.endsWith(".pdf"))) {
				throw new IllegalArgumentException("Only PDF files are allowed");
			}
			if (f.getSize() > 32L * 1024 * 1024) {
				throw new IllegalArgumentException("Each file must be <= 32MB");
			}
		});

		Candidate candidate = candidateRepo.findById(candidateId)
										   .orElseThrow(() -> new IllegalArgumentException(
												   "Candidate not found: " + candidateId));

		List<FileDto> savedDtos = new ArrayList<>();

		for (MultipartFile part : files) {
			String openAiFileId = uploadToOpenAi(part);

			File entity = fileRepo.save(
					File.builder()
						.candidate(candidate)
						.originalFilename(part.getOriginalFilename())
						.openAiFileId(openAiFileId)
						.build()
			);

			savedDtos.add(FileMapper.toDto(entity));
		}

		return UploadResultDto.builder()
							  .candidateId(candidate.getId())
							  .files(savedDtos)
							  .build();
	}

	private String uploadToOpenAi(MultipartFile file) {
		try {
			MultipartBodyBuilder mbb = new MultipartBodyBuilder();
			mbb.part("file", file.getResource())
			   .filename(Objects.requireNonNull(file.getOriginalFilename()))
			   .contentType(MediaType.APPLICATION_PDF);
			mbb.part("purpose", "assistants"); // or "responses"

			OpenAiSavedFileResponseDto resp =
					webClient.post()
							 .uri("/files")
							 .contentType(MediaType.MULTIPART_FORM_DATA)
							 .bodyValue(mbb.build())
							 .retrieve()
							 .bodyToMono(OpenAiSavedFileResponseDto.class)
							 .onErrorResume(e -> Mono.error(new IllegalStateException(
									 "OpenAI upload failed: "
											 + e.getMessage(),
									 e)))
							 .block();

			if (resp == null || resp.getId() == null) {
				throw new IllegalStateException("OpenAI returned empty id");
			}
			String fileId = "file-5scGEiPphrNFtVcsVhSxeE";
			String question = "How many total years of experience in the cv? return only total number of experience "
					+ "years.";

//			OpenAiResponsesRequestDto req =
//					OpenAiResponsesRequestDto.builder()
//											 .model("gpt-4.1")
//											 .input(
//													 OpenAiResponsesRequestDto.Message.builder()
//																					  .role("user")
//																					  .content(OpenAiResponsesRequestDto.Content.inputFile(
//																							  fileId))
//																					  .content(OpenAiResponsesRequestDto.Content.inputText(
//																							  question))
//																					  .build()
//											 )
//											 .build();

//			OpenAiResponsesRequestDto response = webClient.post()
//														  .uri("/responses")
//														  .bodyValue(req)
//														  .retrieve()
//														  .bodyToMono(OpenAiResponsesRequestDto.class) // <-- your
//														  // response DTO from earlier
//														  .block();
//
//			//			String outputText = response.getOutput().get(0).getContent().get(0).getText();
//			System.out.println("AI output: " + outputText);

			return resp.getId();
		} catch (Exception e) {
			throw new IllegalStateException("Failed to upload file to OpenAI: " + file.getOriginalFilename(), e);
		}
	}

	// Minimal response holder for OpenAI /files
	private record OpenAiFileResponse(String id, String object, String filename, String purpose) {

	}
}