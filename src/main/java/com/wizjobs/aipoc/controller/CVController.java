package com.wizjobs.aipoc.controller;

import com.wizjobs.aipoc.dto.ResponseDto;
import com.wizjobs.aipoc.dto.UploadResultDto;
import com.wizjobs.aipoc.service.file.FileService;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static com.wizjobs.aipoc.util.ResponseStatus.FAILURE;
import static com.wizjobs.aipoc.util.ResponseStatus.SUCCESS;

@RestController
@RequestMapping("/api/v1/files")
public class CVController {

	@Value("${file.upload-dir:uploads}")
	private final Path uploadDir;
	private final FileService fileService;

	public CVController(@Value("${file.upload-dir:uploads}") String dir, FileService fileService) throws IOException {
		this.uploadDir = Paths.get(dir).toAbsolutePath().normalize();
		this.fileService = fileService;
		Files.createDirectories(this.uploadDir);
	}

	@PostMapping(path = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ResponseDto<Object>> uploadPdf(@RequestPart("file") @NotNull MultipartFile file)
			throws IOException {

		if (file.isEmpty()) {
			ResponseDto<Object> response =
					ResponseDto
							.builder()
							.status(FAILURE)
							.statusCode(HttpStatus.BAD_REQUEST.value())
							.message("File is empty")
							.timestamp(LocalDateTime.now())
							.data(null)
							.build();
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

		// Basic PDF check (MIME + extension)
		var contentType = file.getContentType();
		var originalName = StringUtils.cleanPath(
				file.getOriginalFilename() == null ? "file.pdf" : file.getOriginalFilename());
		if (!("application/pdf".equalsIgnoreCase(contentType) || originalName.toLowerCase().endsWith(".pdf"))) {
			ResponseDto<Object> response =
					ResponseDto.builder()
							   .status(SUCCESS)
							   .statusCode(HttpStatus.BAD_REQUEST.value())
							   .message("Only PDF files are supported")
							   .timestamp(LocalDateTime.now())
							   .data(null)
							   .build();
			return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
		}

		// Generate a safe filename: <timestamp>_<uuid>.pdf
		String safeName = "%d_%s.pdf".formatted(Instant.now().toEpochMilli(), UUID.randomUUID());
		Path target = uploadDir.resolve(safeName);

		// Save
		Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

		ResponseDto<Object> response =
				ResponseDto
						.builder()
						.status(SUCCESS)
						.statusCode(HttpStatus.CREATED.value())
						.message("File saved successfully")
						.timestamp(LocalDateTime.now())
						.data(Map.of("filename", safeName,
									 "original", originalName,
									 "sizeBytes", file.getSize(),
									 "storedAt", target.toString()))
						.build();
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

//	@PostMapping(value = "/multiple", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//	public ResponseEntity<ResponseDto<UploadResultDto>> uploadFiles(
//			@RequestParam(required = false) Integer candidateId,
//			@RequestPart("files") List<MultipartFile> files
//	) {
//
//		UploadResultDto resultDto = fileService.uploadFileToOpenAI(candidateId, files);
//		ResponseDto<UploadResultDto> response =
//				ResponseDto.<UploadResultDto>builder()
//						   .status(SUCCESS)
//						   .statusCode(HttpStatus.CREATED.value())
//						   .message("File saved successfully")
//						   .timestamp(LocalDateTime.now())
//						   .data(resultDto)
//						   .build();
//		return new ResponseEntity<>(response, HttpStatus.OK);
//	}
}