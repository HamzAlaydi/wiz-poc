package com.wizjobs.aipoc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
public class AipocApplication {

	public static void main(String[] args) {
		SpringApplication.run(AipocApplication.class, args);
	}

}