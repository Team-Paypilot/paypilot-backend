package com.paypilot.backend.auth.exception;

public class InvalidAuthAccountException extends RuntimeException {
    public InvalidAuthAccountException(String message) {
        super(message);
    }
}
