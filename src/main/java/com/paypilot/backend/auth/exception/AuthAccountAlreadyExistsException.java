package com.paypilot.backend.auth.exception;

import com.paypilot.backend.common.constant.MessageConstants;

public class AuthAccountAlreadyExistsException extends RuntimeException {
    public AuthAccountAlreadyExistsException(String email) {
        super(MessageConstants.AUTH_ACCOUNT_ALREADY_EXISTS + email);
    }
}
