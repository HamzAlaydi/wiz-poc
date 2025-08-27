package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wizjobs.aipoc.entity.UseCase;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDateTime;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.UseCaseParam}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UseCaseParamDto implements Serializable {

	private Long id;
	@NotNull
	@Size(max = 255)
	private String paramKey;
	@NotNull
	private String paramValue;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createdAt;
}