package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ai_models")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AiModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "model_id")
	private Long id;

	@Column(name = "provider", nullable = false, length = 100)
	private String provider;

	@Column(unique = true, name = "name", nullable = false, length = 100)
	private String name;

	@Lob
	@Column(name = "description")
	private String description;

	// NUMERIC(3,2) DEFAULT 0.7
	@Column(name = "temperature", precision = 3, scale = 2)
	private java.math.BigDecimal temperature;

	@Column(name = "max_tokens")
	private Integer maxTokens;

	@Column(name = "is_active", nullable = false)
	private Boolean isActive;
}