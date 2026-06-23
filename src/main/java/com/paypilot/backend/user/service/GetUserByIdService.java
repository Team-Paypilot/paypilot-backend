package com.paypilot.backend.user.service;

import com.paypilot.backend.user.mapper.UserApplicationMapper;
import com.paypilot.backend.user.dto.UserResponse;
import com.paypilot.backend.user.exception.UserNotFoundException;
import com.paypilot.backend.user.port.UserReadPort;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class GetUserByIdService {
    private final UserReadPort userReadPort;
    private final UserApplicationMapper userApplicationMapper;

    public GetUserByIdService(UserReadPort userReadPort, UserApplicationMapper userApplicationMapper) {
        this.userReadPort = userReadPort;
        this.userApplicationMapper = userApplicationMapper;
    }

    public UserResponse getUserById(UUID userId) {
        return userReadPort.findUserById(userId)
                .map(userApplicationMapper::toResponse)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
}
