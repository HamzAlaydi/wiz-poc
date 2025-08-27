package com.wizjobs.aipoc.service.ai_config;

import com.wizjobs.aipoc.dto.AiModelConfigRequestDto;
import com.wizjobs.aipoc.dto.AIModelConfigResponseDto;
import com.wizjobs.aipoc.entity.UseCaseParam;

import java.util.List;

public interface AIConfigService {

	AIModelConfigResponseDto createAiModelConfig(AiModelConfigRequestDto dto);

	AIModelConfigResponseDto updateAiModelConfig(Long id, AiModelConfigRequestDto dto);

	List<AIModelConfigResponseDto> fetchAIModelConfig(Long useCaseId);

}