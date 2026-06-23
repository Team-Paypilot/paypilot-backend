package com.paypilot.backend.auth.port;

public interface PasswordHashPort {
    String hashPassword(String rawPassword);

    boolean matches(String rawPassword, String passwordHash);
}
