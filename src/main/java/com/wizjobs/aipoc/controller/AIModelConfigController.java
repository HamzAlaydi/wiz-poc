package com.wizjobs.aipoc.controller;

import com.wizjobs.aipoc.dto.AIModelConfigResponseDto;
import com.wizjobs.aipoc.dto.AiModelConfigRequestDto;
import com.wizjobs.aipoc.dto.ResponseDto;
import com.wizjobs.aipoc.service.ai_config.AIConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

import static com.wizjobs.aipoc.util.ResponseStatus.SUCCESS;

@RestController
@RequestMapping("/api/v1/ai-config")
@RequiredArgsConstructor
public class AIModelConfigController {

	private final AIConfigService aiConfigService;

	@PostMapping
	public ResponseEntity<ResponseDto<AIModelConfigResponseDto>> createAiModel(
			@Valid @RequestBody AiModelConfigRequestDto requestDto) {
		AIModelConfigResponseDto responseDto = aiConfigService.createAiModelConfig(requestDto);
		ResponseDto<AIModelConfigResponseDto> response =
				ResponseDto.<AIModelConfigResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.CREATED.value())
						   .message("AI model config created successfully")
						   .timestamp(LocalDateTime.now())
						   .data(responseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<ResponseDto<List<AIModelConfigResponseDto>>> findAll(
			@RequestParam("useCaseId") Long useCaseId) {
		List<AIModelConfigResponseDto> AIModelConfigResponseDtoList
				= aiConfigService.fetchAIModelConfig(useCaseId);
		ResponseDto<List<AIModelConfigResponseDto>> response =
				ResponseDto.<List<AIModelConfigResponseDto>>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("AI model configs fetched successfully")
						   .timestamp(LocalDateTime.now())
						   .data(AIModelConfigResponseDtoList)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ResponseDto<AIModelConfigResponseDto>> updateAiModelConfig(@PathVariable Long id,
			@Valid @RequestBody AiModelConfigRequestDto dto) {
		AIModelConfigResponseDto responseDto = aiConfigService.updateAiModelConfig(id, dto);
		ResponseDto<AIModelConfigResponseDto> response =
				ResponseDto.<AIModelConfigResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.ACCEPTED.value())
						   .message("AI model config updated successfully")
						   .timestamp(LocalDateTime.now())
						   .data(responseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
	}
}