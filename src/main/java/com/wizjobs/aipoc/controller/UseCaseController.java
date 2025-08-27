package com.wizjobs.aipoc.controller;

import com.wizjobs.aipoc.dto.OpenAiSavedFileResponseDto;
import com.wizjobs.aipoc.dto.ResponseDto;
import com.wizjobs.aipoc.dto.UseCaseParamDto;
import com.wizjobs.aipoc.dto.UseCaseRequestDto;
import com.wizjobs.aipoc.dto.UseCaseResponseDto;
import com.wizjobs.aipoc.entity.UseCaseParam;
import com.wizjobs.aipoc.service.useCase.UseCaseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

import static com.wizjobs.aipoc.util.ResponseStatus.SUCCESS;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/usecase")
class UseCaseController {

	private final UseCaseService useCaseService;

	@PostMapping
	public ResponseEntity<ResponseDto<UseCaseResponseDto>> createUseCase(
			@Valid @RequestBody UseCaseRequestDto useCaseRequestDto) {
		UseCaseResponseDto useCaseResponseDto = useCaseService.create(useCaseRequestDto);
		ResponseDto<UseCaseResponseDto> response =
				ResponseDto.<UseCaseResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.CREATED.value())
						   .message("Use case created successfully")
						   .timestamp(LocalDateTime.now())
						   .data(useCaseResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public Page<UseCaseResponseDto> getAllUseCases(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "10") int size,
			@RequestParam(defaultValue = "id") String sortBy,
			@RequestParam(defaultValue = "true") boolean ascending
	) {
		Sort sort = ascending ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
		Pageable pageable = PageRequest.of(page, size, sort);
		return useCaseService.findAll(pageable);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<ResponseDto<UseCaseResponseDto>> updateUseCase(
			@PathVariable Long id,
			@RequestBody @Valid UseCaseRequestDto useCaseDto) {
		UseCaseResponseDto useCaseResponseDto = useCaseService.updateUseCase(id, useCaseDto);
		ResponseDto<UseCaseResponseDto> response =
				ResponseDto.<UseCaseResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("Use case updated successfully")
						   .timestamp(LocalDateTime.now())
						   .data(useCaseResponseDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping(path = "/exec", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ResponseDto<OpenAiSavedFileResponseDto>> execUseCase(
			@RequestPart("file") @NotNull MultipartFile file,
			@RequestParam("useCaseId") @NotNull Long useCaseId,
			@RequestParam("candidateId") @NotNull Integer candidateId
	) {
		OpenAiSavedFileResponseDto useCaseResultDto = useCaseService.execUseCase(useCaseId, candidateId, file);
		ResponseDto<OpenAiSavedFileResponseDto> response =
				ResponseDto.<OpenAiSavedFileResponseDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.CREATED.value())
						   .message("Use case executed successfully")
						   .timestamp(LocalDateTime.now())
						   .data(useCaseResultDto)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping("/{id}/params")
	public ResponseEntity<ResponseDto<UseCaseParamDto>> getUseCaseParams(@PathVariable Long id) {
		UseCaseParamDto useCaseParam = useCaseService.findByUseCaseId(id);
		ResponseDto<UseCaseParamDto> response =
				ResponseDto.<UseCaseParamDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("Use case config params fetched successfully")
						   .timestamp(LocalDateTime.now())
						   .data(useCaseParam)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PatchMapping("/{id}/params")
	public ResponseEntity<ResponseDto<UseCaseParamDto>> updateUseCaseParams(@PathVariable Long id,
			@RequestBody @Valid UseCaseParamDto useCaseParamDto) {
		UseCaseParamDto useCaseParam = useCaseService.updateUseCaseParam(id, useCaseParamDto);
		ResponseDto<UseCaseParamDto> response =
				ResponseDto.<UseCaseParamDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("Use case config params updated successfully")
						   .timestamp(LocalDateTime.now())
						   .data(useCaseParam)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping("/{id}/params")
	public ResponseEntity<ResponseDto<UseCaseParamDto>> createUseCaseParam(@PathVariable Long id,
			@RequestBody @Valid UseCaseParamDto useCaseParamDto) {
		UseCaseParamDto useCaseParam = useCaseService.createUseCaseParam(id, useCaseParamDto);
		ResponseDto<UseCaseParamDto> response =
				ResponseDto.<UseCaseParamDto>builder()
						   .status(SUCCESS)
						   .statusCode(HttpStatus.OK.value())
						   .message("Use case config params created successfully")
						   .timestamp(LocalDateTime.now())
						   .data(useCaseParam)
						   .build();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}