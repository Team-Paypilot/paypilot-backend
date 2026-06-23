package com.paypilot.backend.auth.service;

import com.paypilot.backend.auth.dto.AuthTokenResponse;
import com.paypilot.backend.auth.dto.RegisterRequest;
import com.paypilot.backend.auth.domain.AuthAccount;
import com.paypilot.backend.auth.exception.AuthAccountAlreadyExistsException;
import com.paypilot.backend.auth.port.AuthAccountReadPort;
import com.paypilot.backend.auth.port.AuthAccountWritePort;
import com.paypilot.backend.auth.port.JwtTokenPort;
import com.paypilot.backend.auth.port.PasswordHashPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegisterService {
    private final AuthAccountReadPort authAccountReadPort;
    private final AuthAccountWritePort authAccountWritePort;
    private final PasswordHashPort passwordHashPort;
    private final JwtTokenPort jwtTokenPort;

    public RegisterService(
            AuthAccountReadPort authAccountReadPort,
            AuthAccountWritePort authAccountWritePort,
            PasswordHashPort passwordHashPort,
            JwtTokenPort jwtTokenPort
    ) {
        this.authAccountReadPort = authAccountReadPort;
        this.authAccountWritePort = authAccountWritePort;
        this.passwordHashPort = passwordHashPort;
        this.jwtTokenPort = jwtTokenPort;
    }

    @Transactional
    public AuthTokenResponse register(RegisterRequest request) {
        String normalizedEmail = request.email().toLowerCase();
        if (authAccountReadPort.existsByEmail(normalizedEmail)) {
            throw new AuthAccountAlreadyExistsException(normalizedEmail);
        }

        AuthAccount authAccount = AuthAccount.create(
                normalizedEmail,
                passwordHashPort.hashPassword(request.password()),
                request.roles()
        );

        return jwtTokenPort.issueToken(authAccountWritePort.save(authAccount));
    }
}
