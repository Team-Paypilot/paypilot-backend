package com.paypilot.backend.user.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserJpaRepo extends JpaRepository<UserEntity, UUID>{

} 
