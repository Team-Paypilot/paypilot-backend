
package com.paypilot.backend.common.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

@Schema(description = "Standard API error response")
public class ErrorResponse {
    @Schema(description = "Error message", example = "User email is required")
    private String message;

    @Schema(description = "Error timestamp")
    private Instant timestamp;

    public ErrorResponse() {
    }

    public ErrorResponse(String message, Instant timestamp) {
        this.message = message;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}
