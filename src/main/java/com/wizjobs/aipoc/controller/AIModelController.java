package com.wizjobs.aipoc.controller;

import com.wizjobs.aipoc.dto.AIModelResponseDto;
import com.wizjobs.aipoc.dto.AiModelRequestDto;
import com.wizjobs.aipoc.dto.ResponseDto;
import com.wizjobs.aipoc.service.ai.AIModelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;

import static com.wizjobs.aipoc.util.ResponseStatus.SUCCESS;

@RestController
@RequestMapping("/api/v1/ai-model")
@RequiredArgsConstructor
class AIModelController {

	private final AIModelService aiModelService;

	@PostMapping
	public ResponseEntity<ResponseDto<AIModelResponseDto>> createAiModel(
			@Valid @RequestBody AiModelRequestDto requestDto) {
		AIModelResponseDto aiModelResponseDto = aiModelService.createAiModel(requestDto);
		ResponseDto<AIModelResponseDto> response =
				ResponseDto.<AIModelResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.CREATED.value())
						   .message("AI model created successfully")
						   .timestamp(LocalDateTime.now())
						   .data(aiModelResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public Page<AIModelResponseDto> findAll(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "true") boolean ascending
	) {
		Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page, size, sort);
		return aiModelService.findAllModels(pageable);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<ResponseDto<AIModelResponseDto>> updateModel(
			@PathVariable Long id,
			@RequestBody @Valid AiModelRequestDto modelRequestDto) {
		AIModelResponseDto groupResponseDto = aiModelService.updateAiModel(id, modelRequestDto);
		ResponseDto<AIModelResponseDto> response =
				ResponseDto.<AIModelResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("AI Model updated successfully")
						   .timestamp(LocalDateTime.now())
						   .data(groupResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}
}