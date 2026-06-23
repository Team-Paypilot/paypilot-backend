package com.paypilot.backend.user.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserJpaRepo extends JpaRepository<UserEntity, UUID>{

} 
