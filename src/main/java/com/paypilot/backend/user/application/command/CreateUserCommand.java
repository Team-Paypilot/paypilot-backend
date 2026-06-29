package com.paypilot.backend.user.application.command;

import java.util.List;

public record CreateUserCommand(
        String name,
        String email,
        String phone,
        List<String> roles
) {
}
