package com.wizjobs.aipoc.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AiProcessedLog {

	@NotNull
	private Long useCaseId;

	@NotNull
	private Long modelId;

	@NotNull
	private Long cvId;

	private String inputData;
	private String outputData;
}