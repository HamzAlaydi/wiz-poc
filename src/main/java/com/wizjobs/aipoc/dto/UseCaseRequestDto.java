package com.wizjobs.aipoc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO for {@link com.wizjobs.aipoc.entity.UseCase}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UseCaseRequestDto implements Serializable {

	@NotNull
	private Long groupId;
	@NotNull(message = "Name is required!")
	@NotBlank(message = "Name cannot be blank!")
	private String name;
	private String description;
}