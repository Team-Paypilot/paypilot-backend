package com.paypilot.backend.auth.exception;

import com.paypilot.backend.common.constant.MessageConstants;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super(MessageConstants.INVALID_EMAIL_OR_PASSWORD);
    }
}
