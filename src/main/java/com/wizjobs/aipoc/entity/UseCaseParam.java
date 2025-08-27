package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "use_case_param", schema = "public", indexes = {
		@Index(name = "idx_use_case_param_use_case_id", columnList = "use_case_id")
}, uniqueConstraints = {
		@UniqueConstraint(name = "use_case_param_use_case_id_param_key_key", columnNames = { "use_case_id",
				"param_key" })
})
public class UseCaseParam {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@NotNull
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JoinColumn(name = "use_case_id", nullable = false)
	private UseCase useCase;

	@Size(max = 255)
	@NotNull
	@Column(name = "param_key", nullable = false)
	private String paramKey;

	@NotNull
	@Column(name = "param_value", nullable = false, length = Integer.MAX_VALUE)
	private String paramValue;

	@ColumnDefault("CURRENT_TIMESTAMP")
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@PrePersist
	void preInsert() {
		if (this.createdAt == null) {
			this.createdAt = LocalDateTime.now();
		}
	}

}