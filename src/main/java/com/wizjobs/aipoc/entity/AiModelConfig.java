package com.wizjobs.aipoc.entity;

import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;

@Entity
@Table(name = "ai_model_config",
		uniqueConstraints = @UniqueConstraint(
				name = "uk_config_usecase_model",
				columnNames = { "use_case_id", "model_id", "name" }
		))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AiModelConfig {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "config_id")
	private Long id;

	@Column(name = "name", nullable = false)
	private String name;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "use_case_id", nullable = false,
			foreignKey = @ForeignKey(name = "fk_config_usecase"))
	private UseCase useCase;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "model_id", nullable = false,
			foreignKey = @ForeignKey(name = "fk_config_model"))
	private AiModel model;


	// JSONB
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(name = "config", columnDefinition = "jsonb")
	private JsonNode config;

	@ColumnDefault("DATETIME DEFAULT NOW()")
	@Column(name = "created_at", nullable = false, updatable = false)
	private LocalDateTime createdAt;

	@Column(name = "is_active", nullable = false)
	private Boolean isActive;

	@PrePersist
	void preInsert() {
		if (this.createdAt == null) {
			this.createdAt = LocalDateTime.now();
		}
	}
}