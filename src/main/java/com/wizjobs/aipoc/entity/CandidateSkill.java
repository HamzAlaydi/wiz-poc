package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "candidate_skills", schema = "public")
public class CandidateSkill {

	@EmbeddedId
	private CandidateSkillId id;

	@MapsId("cvId")
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@OnDelete(action = OnDeleteAction.CASCADE)
	@JoinColumn(name = "cv_id", nullable = false)
	private CV cv;

	@MapsId("skillId")
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "skill_id", nullable = false)
	private Skill skill;

	@Column(name = "experience_years", precision = 4, scale = 2)
	private BigDecimal experienceYears;

	@Column(name = "score", precision = 5, scale = 2)
	private BigDecimal score;

}