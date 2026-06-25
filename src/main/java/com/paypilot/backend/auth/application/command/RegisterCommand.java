package com.paypilot.backend.auth.application.command;

import java.util.List;

public record RegisterCommand(
        String email,
        String password,
        List<String> roles
) {
}
