package com.paypilot.backend.auth.application.port;

import com.paypilot.backend.auth.domain.model.AuthAccount;
import java.util.Optional;

public interface AuthAccountReadPort {
    boolean existsByEmail(String email);

    Optional<AuthAccount> findByEmail(String email);
}
