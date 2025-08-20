package com.wizjobs.aipoc.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.time.Instant;
import java.time.LocalDateTime;

@Value
@Builder
public class AILogDto {

	String id;
	String message;
	Integer useCaseId;
	Integer modelId;
	Integer cvId;
	String inputData;
	String outputData;
	LocalDateTime processedAt;
}