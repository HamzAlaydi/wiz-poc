package com.wizjobs.aipoc.service.ai;

import com.wizjobs.aipoc.dto.AIModelResponseDto;
import com.wizjobs.aipoc.dto.AiModelRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AIModelService {
	AIModelResponseDto createAiModel(AiModelRequestDto dto);
	Page<AIModelResponseDto> findAllModels(Pageable pageable);
	AIModelResponseDto updateAiModel(Long id, AiModelRequestDto dto);
}