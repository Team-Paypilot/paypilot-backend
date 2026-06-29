package com.paypilot.backend.user.application.query;

import com.paypilot.backend.user.application.mapper.UserApplicationMapper;
import com.paypilot.backend.user.application.port.UserReadPort;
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

    public List<UserQueryResult> getAllUsers() {
        return userReadPort.findAllUsers().stream()
                .map(userApplicationMapper::toQueryResult)
                .toList();
    }
}
