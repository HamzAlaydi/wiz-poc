package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.AiModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AiModelRepository extends JpaRepository<AiModel, Long> {
	boolean existsByNameIgnoreCase(String name);
}