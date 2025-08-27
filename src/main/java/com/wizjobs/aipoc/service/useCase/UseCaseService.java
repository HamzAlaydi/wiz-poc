package com.wizjobs.aipoc.service.useCase;

import com.wizjobs.aipoc.dto.OpenAiSavedFileResponseDto;
import com.wizjobs.aipoc.dto.UseCaseParamDto;
import com.wizjobs.aipoc.dto.UseCaseRequestDto;
import com.wizjobs.aipoc.dto.UseCaseResponseDto;
import com.wizjobs.aipoc.entity.UseCaseParam;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

public interface UseCaseService {

	UseCaseResponseDto create(@Valid UseCaseRequestDto dto);

	Page<UseCaseResponseDto> findAll(Pageable pageable);

	UseCaseResponseDto updateUseCase(Long id, UseCaseRequestDto dto);

	OpenAiSavedFileResponseDto execUseCase(Long useCaseId, Integer candidateId, MultipartFile file);

	UseCaseParamDto findByUseCaseId(Long useCaseId);

	UseCaseParamDto updateUseCaseParam(Long useCaseId, UseCaseParamDto useCaseParamDto);

	UseCaseParamDto createUseCaseParam(Long useCaseId, UseCaseParamDto useCaseParamDto);

}