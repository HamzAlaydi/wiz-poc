package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.AiModelConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AiModelConfigRepository extends JpaRepository<AiModelConfig, Long> {

	List<AiModelConfig> findAllByUseCaseId(Long useCaseId);
	AiModelConfig findByUseCaseId(Long useCaseId);

}