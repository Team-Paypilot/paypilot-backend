package com.paypilot.backend.auth.port;

import com.paypilot.backend.auth.domain.AuthAccount;
import java.util.Optional;

public interface AuthAccountReadPort {
    boolean existsByEmail(String email);

    Optional<AuthAccount> findByEmail(String email);
}
