package com.wizjobs.aipoc.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "use_case_group", schema = "public")
public class Group {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false)
	private Long id;

	@Size(max = 255)
	@NotNull
	@Column(unique = true, name = "name", nullable = false)
	private String name;

	@Column(name = "description", length = Integer.MAX_VALUE)
	private String description;

	@OneToMany(mappedBy = "group", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	private Set<UseCase> useCases = new LinkedHashSet<>();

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