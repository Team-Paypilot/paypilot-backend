package com.paypilot.backend.user.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.UUID;

@Schema(description = "Result returned after a user is created")
public record CreateUserResponse(
        @Schema(description = "Created user identifier", example = "4b9fd26f-2e1f-4b1d-bf63-d12f72883a31")
        UUID userId
) {
}
