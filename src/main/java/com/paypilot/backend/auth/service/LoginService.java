package com.paypilot.backend.auth.service;

import com.paypilot.backend.auth.dto.AuthTokenResponse;
import com.paypilot.backend.auth.dto.LoginRequest;
import com.paypilot.backend.auth.domain.AuthAccount;
import com.paypilot.backend.auth.exception.InvalidCredentialsException;
import com.paypilot.backend.auth.port.AuthAccountReadPort;
import com.paypilot.backend.auth.port.JwtTokenPort;
import com.paypilot.backend.auth.port.PasswordHashPort;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private final AuthAccountReadPort authAccountReadPort;
    private final PasswordHashPort passwordHashPort;
    private final JwtTokenPort jwtTokenPort;

    public LoginService(
            AuthAccountReadPort authAccountReadPort,
            PasswordHashPort passwordHashPort,
            JwtTokenPort jwtTokenPort
    ) {
        this.authAccountReadPort = authAccountReadPort;
        this.passwordHashPort = passwordHashPort;
        this.jwtTokenPort = jwtTokenPort;
    }

    public AuthTokenResponse login(LoginRequest request) {
        AuthAccount authAccount = authAccountReadPort.findByEmail(request.email().toLowerCase())
                .orElseThrow(InvalidCredentialsException::new);

        if (!authAccount.isEnabled() || !passwordHashPort.matches(request.password(), authAccount.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        return jwtTokenPort.issueToken(authAccount);
    }
}
