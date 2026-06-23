package com.paypilot.backend.user.port;

import com.paypilot.backend.user.domain.User;

public interface UserWritePort {
    User save(User user);
}
