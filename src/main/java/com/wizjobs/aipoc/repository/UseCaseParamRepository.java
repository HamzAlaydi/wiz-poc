package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.UseCaseParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface UseCaseParamRepository extends JpaRepository<UseCaseParam, Long> {

	UseCaseParam findByUseCaseId(Long useCaseId);
}