package com.paypilot.backend.auth.domain.model;

import com.paypilot.backend.auth.domain.exception.InvalidAuthAccountException;
import com.paypilot.backend.common.constant.ApplicationConstants;
import com.paypilot.backend.common.constant.MessageConstants;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthAccount {
    private UUID id;
    private String email;
    private String passwordHash;
    private boolean enabled;
    private Instant createdAt;
    private Instant updatedAt;
    private List<String> roles;

    public static AuthAccount create(String email, String passwordHash, List<String> roles) {
        validateEmail(email);
        validatePasswordHash(passwordHash);

        return AuthAccount.builder()
                .email(email.toLowerCase())
                .passwordHash(passwordHash)
                .enabled(true)
                .roles(roles == null || roles.isEmpty() ? List.of(ApplicationConstants.DEFAULT_USER_ROLE) : List.copyOf(roles))
                .build();
    }

    private static void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidAuthAccountException(MessageConstants.EMAIL_REQUIRED);
        }
    }

    private static void validatePasswordHash(String passwordHash) {
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new InvalidAuthAccountException(MessageConstants.PASSWORD_HASH_REQUIRED);
        }
    }
}
