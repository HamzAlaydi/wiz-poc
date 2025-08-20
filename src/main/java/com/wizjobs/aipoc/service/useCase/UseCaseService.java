package com.wizjobs.aipoc.service.useCase;

import com.wizjobs.aipoc.dto.UseCaseRequestDto;
import com.wizjobs.aipoc.dto.UseCaseResponseDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UseCaseService {

	UseCaseResponseDto create(@Valid UseCaseRequestDto dto);
	Page<UseCaseResponseDto> findAll(Pageable pageable);
	UseCaseResponseDto updateUseCase(Long id, UseCaseRequestDto dto);


}