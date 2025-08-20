package com.wizjobs.aipoc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.AiModel}
 */
@Data
@Value
public class AIModelResponseDto implements Serializable {

	Long id;
	@NotNull
	@NotBlank
	String provider;
	String name;
	String description;
	BigDecimal temperature;
	@Positive
	Integer maxTokens;
	Boolean isActive;
}