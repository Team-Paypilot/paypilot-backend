package com.paypilot.backend.auth.application.command;

import com.paypilot.backend.auth.domain.model.AuthAccount;
import com.paypilot.backend.auth.domain.exception.AuthAccountAlreadyExistsException;
import com.paypilot.backend.auth.application.port.AuthAccountReadPort;
import com.paypilot.backend.auth.application.port.AuthAccountWritePort;
import com.paypilot.backend.auth.application.port.JwtTokenPort;
import com.paypilot.backend.auth.application.port.PasswordHashPort;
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
    public AuthTokenResult register(RegisterCommand command) {
        String normalizedEmail = command.email().toLowerCase();
        if (authAccountReadPort.existsByEmail(normalizedEmail)) {
            throw new AuthAccountAlreadyExistsException(normalizedEmail);
        }

        AuthAccount authAccount = AuthAccount.create(
                normalizedEmail,
                passwordHashPort.hashPassword(command.password()),
                command.roles()
        );

        return jwtTokenPort.issueToken(authAccountWritePort.save(authAccount));
    }
}
