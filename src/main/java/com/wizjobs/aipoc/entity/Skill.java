package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "skills", schema = "public", uniqueConstraints = {
		@UniqueConstraint(name = "skills_skill_name_key", columnNames = { "skill_name" }) })
public class Skill {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "skill_id", nullable = false)
	private Integer id;

	@Column(name = "skill_name", nullable = false, length = 100)
	private String skillName;

	@Column(name = "created_at", nullable = false, updatable = false)
	private Instant createdAt;

}