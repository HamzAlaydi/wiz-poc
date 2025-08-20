package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wizjobs.aipoc.entity.Group;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Value;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * DTO for {@link Group}
 */
@Data
@Value
public class GroupRequestDto implements Serializable {

	@NotNull
	@Size(max = 255)
	String name;
	String description;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	LocalDateTime createdAt;
}