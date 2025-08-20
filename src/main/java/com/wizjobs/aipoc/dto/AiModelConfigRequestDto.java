package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.databind.JsonNode;
import com.wizjobs.aipoc.entity.AiModel;
import com.wizjobs.aipoc.entity.UseCase;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.AiModelConfig}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AiModelConfigRequestDto implements Serializable {

	@NotNull
	private Long useCaseId;
	@NotNull
	private Long aiModelId;
	private JsonNode config;
	private String name;
}