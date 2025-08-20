package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.File;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;

public interface FileRepository extends JpaRepository<File, Long> {

}