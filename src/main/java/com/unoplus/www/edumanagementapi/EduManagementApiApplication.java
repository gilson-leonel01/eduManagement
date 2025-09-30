package com.unoplus.www.edumanagementapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class EduManagementApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EduManagementApiApplication.class, args);
	}
}