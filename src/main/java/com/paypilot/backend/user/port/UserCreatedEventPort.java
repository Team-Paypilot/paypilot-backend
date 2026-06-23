package com.paypilot.backend.user.port;

import com.paypilot.backend.user.domain.User;

public interface UserCreatedEventPort {
    void publishUserCreatedEvent(User user);
}
