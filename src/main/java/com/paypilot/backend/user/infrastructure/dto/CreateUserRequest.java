package com.paypilot.backend.user.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Schema(description = "Command used to create a PayPilot user")
public record CreateUserRequest(
        @Schema(description = "Full name of the user", example = "Ashu Pandey")
        @NotBlank(message = "User name is required")
        String name,

        @Schema(description = "Email address of the user", example = "ashu@example.com")
        @NotBlank(message = "User email is required")
        String email,

        @Schema(description = "Phone number of the user", example = "+919999999999")
        @NotBlank(message = "User phone is required")
        String phone,

        @Schema(description = "Roles assigned to the user", example = "[\"CUSTOMER\"]")
        List<String> roles
) {
}
