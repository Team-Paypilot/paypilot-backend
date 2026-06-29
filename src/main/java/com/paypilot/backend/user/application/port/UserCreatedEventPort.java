package com.paypilot.backend.user.application.port;

import com.paypilot.backend.user.domain.model.User;

public interface UserCreatedEventPort {
    void publishUserCreatedEvent(User user);
}
