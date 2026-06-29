package com.paypilot.backend.auth.infrastructure.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Schema(description = "Command used to register an auth account")
public record RegisterRequest(
        @Schema(description = "Email address used for login", example = "ashu@example.com")
        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,

        @Schema(description = "Plain-text password. It is hashed before persistence.", example = "Password@123")
        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must contain at least 8 characters")
        String password,

        @Schema(description = "Roles assigned to the account", example = "[\"USER\"]")
        List<String> roles
) {
}
