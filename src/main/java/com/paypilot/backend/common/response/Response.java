package com.paypilot.backend.common.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDateTime;

@Schema(description = "Standard API response wrapper")
public class Response<T> {
    @Schema(description = "Whether the request succeeded", example = "true")
    private boolean success;

    @Schema(description = "Human-readable response message", example = "User created successfully")
    private String message;

    @Schema(description = "Error detail when the request fails", example = "User email is required")
    private String error;

    @Schema(description = "Response payload")
    private T data;

    @Schema(description = "Response timestamp", example = "2026-06-20T10:15:30")
    private LocalDateTime timestamp;

    public Response(boolean success, String message, String error, T data, LocalDateTime timestamp) {
        this.success = success;
        this.message = message;
        this.error = error;
        this.data = data;
        this.timestamp = timestamp;
    }


    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
