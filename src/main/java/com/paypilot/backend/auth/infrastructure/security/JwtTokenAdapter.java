package com.paypilot.backend.auth.infrastructure.security;

import com.paypilot.backend.auth.application.command.AuthTokenResult;
import com.paypilot.backend.auth.application.port.JwtTokenPort;
import com.paypilot.backend.auth.domain.model.AuthAccount;
import com.paypilot.backend.common.constant.ApplicationConstants;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenAdapter implements JwtTokenPort {
    private final JwtEncoder jwtEncoder;
    private final String issuer;
    private final long expirationMinutes;

    public JwtTokenAdapter(
            JwtEncoder jwtEncoder,
            @Value("${paypilot.security.jwt.issuer}") String issuer,
            @Value("${paypilot.security.jwt.expiration-minutes}") long expirationMinutes
    ) {
        this.jwtEncoder = jwtEncoder;
        this.issuer = issuer;
        this.expirationMinutes = expirationMinutes;
    }

    @Override
    public AuthTokenResult issueToken(AuthAccount authAccount) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(expirationMinutes, ChronoUnit.MINUTES);

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .issuedAt(now)
                .expiresAt(expiresAt)
                .subject(authAccount.getEmail())
                .claim(ApplicationConstants.JWT_ACCOUNT_ID_CLAIM, authAccount.getId().toString())
                .claim(ApplicationConstants.JWT_ROLES_CLAIM, authAccount.getRoles())
                .build();

        JwsHeader headers = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(headers, claims)).getTokenValue();
        return new AuthTokenResult(token, ApplicationConstants.BEARER_TOKEN_TYPE, expiresAt);
    }
}
