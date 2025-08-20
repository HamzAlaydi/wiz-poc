package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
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
@Table(name = "candidate_cvs", schema = "public")
public class CV {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "cv_id", nullable = false)
	private Integer id;

	@ManyToOne(fetch = FetchType.LAZY)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JoinColumn(name = "candidate_id")
	private Candidate candidate;

	@Column(name = "file_name")
	private String fileName;

	@Column(name = "file_path", length = Integer.MAX_VALUE)
	private String filePath;

	@Column(name = "cv_text", length = Integer.MAX_VALUE)
	private String cvText;

	@ColumnDefault("DATETIME DEFAULT NOW()")
	@Column(name = "uploaded_at")
	private LocalDateTime uploadedAt;

}