package com.paypilot.backend.user.application.port;

import com.paypilot.backend.user.domain.model.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserReadPort {
    List<User> findAllUsers();

    Optional<User> findUserById(UUID userId);
}
