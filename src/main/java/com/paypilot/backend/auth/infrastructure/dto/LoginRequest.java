package com.paypilot.backend.auth.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Command used to authenticate an existing account")
public record LoginRequest(
        @Schema(description = "Email address used for login", example = "ashu@example.com")
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,

        @Schema(description = "Plain-text password", example = "Password@123")
        @NotBlank(message = "Password is required")
        String password
) {
}
