package com.paypilot.backend.auth.application.command;

import java.time.Instant;

public record AuthTokenResult(
        String accessToken,
        String tokenType,
        Instant expiresAt
) {
}
