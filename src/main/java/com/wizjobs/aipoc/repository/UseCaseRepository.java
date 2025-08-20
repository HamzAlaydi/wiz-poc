package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.UseCase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UseCaseRepository extends JpaRepository<UseCase, Long> {
	boolean existsByNameIgnoreCase(String name);
}