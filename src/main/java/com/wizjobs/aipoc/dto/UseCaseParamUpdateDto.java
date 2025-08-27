package com.wizjobs.aipoc.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.UseCaseParam}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UseCaseParamUpdateDto implements Serializable {

	@NotNull
	@Size(max = 255)
	private String paramKey;
	@NotNull
	private String paramValue;
}