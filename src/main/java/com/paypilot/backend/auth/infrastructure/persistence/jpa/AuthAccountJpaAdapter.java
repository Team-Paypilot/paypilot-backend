package com.paypilot.backend.auth.infrastructure.persistence.jpa;

import com.paypilot.backend.auth.domain.model.AuthAccount;
import com.paypilot.backend.auth.application.port.AuthAccountReadPort;
import com.paypilot.backend.auth.application.port.AuthAccountWritePort;
import com.paypilot.backend.auth.infrastructure.persistence.jpa.AuthPersistenceMapper;
import java.util.Optional;
import org.springframework.stereotype.Component;

@Component
public class AuthAccountJpaAdapter implements AuthAccountReadPort, AuthAccountWritePort {
    private final AuthAccountJpaRepo authAccountJpaRepo;
    private final AuthPersistenceMapper authPersistenceMapper;

    public AuthAccountJpaAdapter(AuthAccountJpaRepo authAccountJpaRepo, AuthPersistenceMapper authPersistenceMapper) {
        this.authAccountJpaRepo = authAccountJpaRepo;
        this.authPersistenceMapper = authPersistenceMapper;
    }

    @Override
    public boolean existsByEmail(String email) {
        return authAccountJpaRepo.existsByEmail(email);
    }

    @Override
    public Optional<AuthAccount> findByEmail(String email) {
        return authAccountJpaRepo.findByEmail(email)
                .map(authPersistenceMapper::toDomain);
    }

    @Override
    public AuthAccount save(AuthAccount authAccount) {
        return authPersistenceMapper.toDomain(authAccountJpaRepo.save(authPersistenceMapper.toEntity(authAccount)));
    }
}
