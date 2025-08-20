package com.wizjobs.aipoc.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.wizjobs.aipoc.entity.Group;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for {@link Group}
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupResponseDto implements Serializable {

	private Long id;
	@NotNull
	@Size(max = 255)
	private String name;
	private String description;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime createdAt;
}