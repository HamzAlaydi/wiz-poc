package com.wizjobs.aipoc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Value;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.AiModel}
 */
@Data
@Value
public class AiModelRequestDto implements Serializable {

	@NotNull
	@NotEmpty
	@NotBlank
	String provider;
	@NotNull
	@NotEmpty
	@NotBlank
	String modelName;
	String description;
	BigDecimal temperature;
	Integer maxTokens;
	@NotNull
	Boolean isActive;
}