package com.paypilot.backend.auth.infrastructure.dto;

import com.paypilot.backend.common.constant.ApplicationConstants;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

@Schema(description = "JWT token response")
public record AuthTokenResponse(
        @Schema(description = "JWT access token to paste into Swagger Authorize", example = "eyJhbGciOiJIUzI1NiJ9...")
        String accessToken,

        @Schema(description = "Token type", example = ApplicationConstants.BEARER_TOKEN_TYPE)
        String tokenType,

        @Schema(description = "Token expiration timestamp")
        Instant expiresAt
) {
}
