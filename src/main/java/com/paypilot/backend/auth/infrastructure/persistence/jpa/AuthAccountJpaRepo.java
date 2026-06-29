package com.paypilot.backend.auth.infrastructure.persistence.jpa;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthAccountJpaRepo extends JpaRepository<AuthAccountEntity, UUID> {
    boolean existsByEmail(String email);

    Optional<AuthAccountEntity> findByEmail(String email);
}
