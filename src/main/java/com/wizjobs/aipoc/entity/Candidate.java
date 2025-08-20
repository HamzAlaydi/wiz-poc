package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@Entity
@Table(name = "candidates", schema = "public", uniqueConstraints = {
		@UniqueConstraint(name = "candidates_email_key", columnNames = { "email" }) })
public class Candidate {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "candidate_id", nullable = false)
	private Integer id;

	@Column(name = "full_name", nullable = false)
	private String fullName;

	@Column(name = "email")
	private String email;

	@Column(name = "phone", length = 50)
	private String phone;

	@ColumnDefault("DATETIME DEFAULT NOW()")
	@Column(name = "created_at")
	private LocalDateTime createdAt;

}