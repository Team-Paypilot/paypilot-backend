package com.paypilot.backend.user.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Schema(description = "User read model returned by query APIs")
public record UserResponse(
        @Schema(description = "User identifier", example = "4b9fd26f-2e1f-4b1d-bf63-d12f72883a31")
        UUID id,

        @Schema(description = "Full name of the user", example = "Ashu Pandey")
        String name,

        @Schema(description = "Email address of the user", example = "ashu@example.com")
        String email,

        @Schema(description = "Phone number of the user", example = "+919999999999")
        String phone,

        @Schema(description = "Creation timestamp")
        Instant createdAt,

        @Schema(description = "Last update timestamp")
        Instant updatedAt,

        @Schema(description = "Roles assigned to the user", example = "[\"CUSTOMER\"]")
        List<String> roles
) {
}
