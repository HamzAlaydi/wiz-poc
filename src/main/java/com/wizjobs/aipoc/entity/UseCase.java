package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "use_cases", schema = "public", uniqueConstraints = {
		@UniqueConstraint(name = "uk_usecase_name", columnNames = { "name" })
})
public class UseCase {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "use_case_id", nullable = false)
	private Long id;

	@Size(max = 150)
	@NotNull
	@Column(name = "name", nullable = false, length = 150)
	private String name;

	@Lob
	@Column(name = "description")
	private String description;

	@NotNull
	@Column(name = "created_at", nullable = false)
	private LocalDateTime createdAt;

	@ManyToOne(fetch = FetchType.EAGER)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JoinColumn(name = "group_id")
	private Group group;

	@OneToMany
	@JoinColumn(name = "use_case_id")
	private Set<AiModelConfig> aiModelConfigs = new LinkedHashSet<>();

	@PrePersist
	void preInsert() {
		if (this.createdAt == null) {
			this.createdAt = LocalDateTime.now();
		}
	}

}