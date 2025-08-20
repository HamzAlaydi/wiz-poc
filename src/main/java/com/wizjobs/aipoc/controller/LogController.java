package com.wizjobs.aipoc.controller;

import com.wizjobs.aipoc.dto.ResponseDto;
import com.wizjobs.aipoc.entity.AILogs;
import com.wizjobs.aipoc.repository.LogRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
@RequestMapping("/api/v1/ai")
@AllArgsConstructor
public class LogController {

	private final LogRepository logRepository;
	private final DataSource dataSource;

	@PostMapping("/cv/query")
	public void logSomething(@RequestBody String message) {
		AILogs log = new AILogs();
		log.setMessage(message);
		logRepository.save(log);
	}

//	@GetMapping("/health/test")
//	public ResponseEntity<ResponseDto<String>> healthCheck() {
//		return checkHealth();
//	}
//
//	private String checkHealth() {
//		String message = "";
//		try (Connection conn = dataSource.getConnection()) {
//			if (conn.isValid(2)) { // 2 seconds timeout
//				message = "API is UP and DB is reachable ✅";
//			} else {
//				message = "API is UP but DB is NOT reachable ❌";
//			}
//		} catch (Exception e) {
//			message = "API is UP but DB connection failed: ";
//		}
//
//	}
}