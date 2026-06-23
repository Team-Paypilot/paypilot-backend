package com.paypilot.backend.user.exception;

import com.paypilot.backend.common.constant.MessageConstants;
import java.util.UUID;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(UUID userId) {
        super(MessageConstants.USER_NOT_FOUND + userId);
    }
}
