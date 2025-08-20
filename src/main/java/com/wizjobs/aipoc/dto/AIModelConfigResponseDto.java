package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.AiModelConfig}
 */
@Data
@Value
public class AIModelConfigResponseDto implements Serializable {

	Long id;
	UseCaseResponseDto useCase;
	AIModelResponseDto model;
	JsonNode config;
	boolean isActive;
	String name;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	LocalDateTime createdAt;
}