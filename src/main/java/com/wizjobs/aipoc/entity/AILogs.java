package com.wizjobs.aipoc.entity;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "logs")
public class AILogs {

	@Id
	private String id;
	private String message;
	private Integer useCaseId;
	private Integer modelId;
	private Integer cvId;
	private String inputData;
	private String outputData;
	private LocalDateTime processedAt;
}