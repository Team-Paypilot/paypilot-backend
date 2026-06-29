package com.paypilot.backend.auth.application.port;

public interface PasswordHashPort {
    String hashPassword(String rawPassword);

    boolean matches(String rawPassword, String passwordHash);
}
