package com.paypilot.backend.user.domain.service;

import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.user.port.UserWritePort;
import org.springframework.stereotype.Service;

@Service
public class UserCreationDomainService {
    private final UserWritePort userWritePort;

    public UserCreationDomainService(UserWritePort userWritePort) {
        this.userWritePort = userWritePort;
    }

    public User save(User user) {
        return userWritePort.save(user);
    }
}
