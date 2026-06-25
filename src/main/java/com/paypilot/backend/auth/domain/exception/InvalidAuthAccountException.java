package com.paypilot.backend.auth.domain.exception;

public class InvalidAuthAccountException extends RuntimeException {
    public InvalidAuthAccountException(String message) {
        super(message);
    }
}
