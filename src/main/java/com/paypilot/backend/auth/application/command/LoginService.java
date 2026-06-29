package com.paypilot.backend.auth.application.command;

import com.paypilot.backend.auth.domain.model.AuthAccount;
import com.paypilot.backend.auth.domain.exception.InvalidCredentialsException;
import com.paypilot.backend.auth.application.port.AuthAccountReadPort;
import com.paypilot.backend.auth.application.port.JwtTokenPort;
import com.paypilot.backend.auth.application.port.PasswordHashPort;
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

    public AuthTokenResult login(LoginCommand command) {
        AuthAccount authAccount = authAccountReadPort.findByEmail(command.email().toLowerCase())
                .orElseThrow(InvalidCredentialsException::new);

        if (!authAccount.isEnabled() || !passwordHashPort.matches(command.password(), authAccount.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        return jwtTokenPort.issueToken(authAccount);
    }
}
