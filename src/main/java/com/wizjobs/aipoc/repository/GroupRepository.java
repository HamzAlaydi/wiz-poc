package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.Group;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
	boolean existsByNameIgnoreCase(String name);
	@Query("SELECT DISTINCT g FROM Group g LEFT JOIN FETCH g.useCases")
	List<Group> findAllWithUseCases();
}