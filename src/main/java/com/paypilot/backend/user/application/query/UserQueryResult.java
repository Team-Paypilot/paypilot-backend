package com.paypilot.backend.user.application.query;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record UserQueryResult(
        UUID id,
        String name,
        String email,
        String phone,
        Instant createdAt,
        Instant updatedAt,
        List<String> roles
) {
}
