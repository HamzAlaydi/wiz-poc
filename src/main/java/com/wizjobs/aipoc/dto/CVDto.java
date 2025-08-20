package com.wizjobs.aipoc.dto;

import com.wizjobs.aipoc.entity.Candidate;
import lombok.Builder;
import lombok.Value;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDateTime;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.CV}
 */
@Value
@Builder
public class CVDto implements Serializable {

	Integer id;
	Candidate candidate;
	String fileName;
	String filePath;
	String cvText;
	LocalDateTime uploadedAt;
}