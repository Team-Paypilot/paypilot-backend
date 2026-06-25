package com.paypilot.backend.user.application.query;

import com.paypilot.backend.user.application.mapper.UserApplicationMapper;
import com.paypilot.backend.user.domain.exception.UserNotFoundException;
import com.paypilot.backend.user.application.port.UserReadPort;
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

    public UserQueryResult getUserById(UUID userId) {
        return userReadPort.findUserById(userId)
                .map(userApplicationMapper::toQueryResult)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }
}
