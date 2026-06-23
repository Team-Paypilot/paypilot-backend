package com.paypilot.backend.user.service;

import com.paypilot.backend.user.mapper.UserApplicationMapper;
import com.paypilot.backend.user.dto.UserResponse;
import com.paypilot.backend.user.port.UserReadPort;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GetAllUsersService {
    private final UserReadPort userReadPort;
    private final UserApplicationMapper userApplicationMapper;

    public GetAllUsersService(UserReadPort userReadPort, UserApplicationMapper userApplicationMapper) {
        this.userReadPort = userReadPort;
        this.userApplicationMapper = userApplicationMapper;
    }

    public List<UserResponse> getAllUsers() {
        return userReadPort.findAllUsers().stream()
                .map(userApplicationMapper::toResponse)
                .toList();
    }
}
