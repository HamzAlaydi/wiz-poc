package com.wizjobs.aipoc.repository;

import com.wizjobs.aipoc.entity.AILogs;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogRepository extends MongoRepository<AILogs, String> {
}