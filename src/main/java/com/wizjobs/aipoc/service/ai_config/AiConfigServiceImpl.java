package com.wizjobs.aipoc.service.ai_config;

import com.wizjobs.aipoc.repository.UseCaseParamRepository;
import com.wizjobs.aipoc.dto.AIModelConfigResponseDto;
import com.wizjobs.aipoc.dto.AiModelConfigRequestDto;
import com.wizjobs.aipoc.entity.AiModel;
import com.wizjobs.aipoc.entity.AiModelConfig;
import com.wizjobs.aipoc.entity.UseCase;
import com.wizjobs.aipoc.exception.NotFoundException;
import com.wizjobs.aipoc.mapper.AIConfigMapper;
import com.wizjobs.aipoc.repository.AiModelConfigRepository;
import com.wizjobs.aipoc.repository.AiModelRepository;
import com.wizjobs.aipoc.repository.UseCaseRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AiConfigServiceImpl implements AIConfigService {

	private final AiModelConfigRepository configRepository;
	private final AiModelRepository modelRepository;
	private final UseCaseRepository useCaseRepository;
	private final AIConfigMapper mapper;
	private final UseCaseParamRepository paramRepository;

	@Override
	@Transactional
	public AIModelConfigResponseDto createAiModelConfig(AiModelConfigRequestDto dto) {
		UseCase useCase = useCaseRepository.findById(dto.getUseCaseId())
										   .orElseThrow(() -> new NotFoundException("Use case not found"));
		AiModel aiModel = modelRepository.findById(dto.getAiModelId())
										 .orElseThrow(() -> new NotFoundException("AI model not found"));
		AiModelConfig aiModelConfig = mapper.toEntity(dto);
		aiModelConfig.setUseCase(useCase);
		aiModelConfig.setModel(aiModel);
		return mapper.toDto(configRepository.save(aiModelConfig));
	}

	@Override
	@Transactional
	public AIModelConfigResponseDto updateAiModelConfig(Long id, AiModelConfigRequestDto dto) {
		AiModelConfig existingConfig = configRepository.findById(id)
													   .orElseThrow(() -> new EntityNotFoundException(
															   "AI Model Config not found with id " + id));
		// Update relations if provided
		if (dto.getUseCaseId() != null) {
			UseCase useCase = useCaseRepository.findById(dto.getUseCaseId())
											   .orElseThrow(() -> new EntityNotFoundException(
													   "UseCase not found with id " + dto.getUseCaseId()));
			existingConfig.setUseCase(useCase);
		}
		if (dto.getAiModelId() != null) {
			AiModel aiModel = modelRepository.findById(dto.getAiModelId())
											 .orElseThrow(() -> new EntityNotFoundException(
													 "AI Model not found with id " + dto.getAiModelId()));
			existingConfig.setModel(aiModel);
		}
		mapper.partialUpdate(dto, existingConfig);
		AiModelConfig updatedConfig = configRepository.save(existingConfig);
		return mapper.toDto(updatedConfig);

		//		//		UseCase useCase = useCaseRepository.findById(dto.getUseCaseId())
		////										   .orElseThrow(() -> new NotFoundException("Use case not found"));
		////		AiModel aiModel = modelRepository.findById(dto.getAiModelId())
		////										 .orElseThrow(() -> new NotFoundException("AI model not found"));
		//		AiModelConfig aiModelConfig = mapper.toEntity(dto);
		//		aiModelConfig.setUseCase(useCase);
		//		aiModelConfig.setModel(aiModel);
		//		mapper.partialUpdate(dto, aiModelConfig);
		//		return mapper.toDto(configRepository.save(aiModelConfig));
	}

	@Override
	@Transactional
	public List<AIModelConfigResponseDto> fetchAIModelConfig(Long useCaseId) {
		List<AiModelConfig> aiModelConfigList = configRepository.findAllByUseCaseId(useCaseId);
		System.out.println("AI Config List" + aiModelConfigList);
		return aiModelConfigList.stream()
								.map(mapper::toDto)
								.toList();
	}


}