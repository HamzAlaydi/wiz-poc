package com.wizjobs.aipoc.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class CandidateSkillId implements Serializable {

	@Serial
	private static final long serialVersionUID = 1856449520345034866L;
	@Column(name = "cv_id", nullable = false)
	private Integer cvId;

	@Column(name = "skill_id", nullable = false)
	private Integer skillId;

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o))
			return false;
		CandidateSkillId entity = (CandidateSkillId) o;
		return Objects.equals(this.cvId, entity.cvId) && Objects.equals(this.skillId, entity.skillId);
	}

	@Override
	public int hashCode() {
		return Objects.hash(cvId, skillId);
	}

}