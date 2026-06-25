package com.paypilot.backend.user.application.port;

import com.paypilot.backend.user.domain.model.User;

public interface UserWritePort {
    User save(User user);
}
