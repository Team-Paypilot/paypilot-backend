package com.paypilot.backend;

import com.paypilot.backend.auth.persistence.AuthAccountEntity;
import com.paypilot.backend.auth.persistence.AuthAccountJpaRepo;
import com.paypilot.backend.user.readmodel.UserMongoRepo;
import com.paypilot.backend.user.persistence.UserEntity;
import com.paypilot.backend.user.persistence.UserJpaRepo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@SpringBootApplication
@EntityScan(basePackageClasses = {UserEntity.class, AuthAccountEntity.class})
@EnableJpaRepositories(basePackageClasses = {UserJpaRepo.class, AuthAccountJpaRepo.class})
@EnableMongoRepositories(basePackageClasses = UserMongoRepo.class)
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
	}
}
