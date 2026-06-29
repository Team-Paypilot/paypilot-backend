package com.paypilot.backend.user.domain.model;

import com.paypilot.backend.user.domain.exception.InvalidUserException;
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
public class User {
    private UUID id;
    private String name;
    private String email;
    private String phone;
    private Instant createdAt;
    private Instant updatedAt;
    private List<String> roles;

    public static User create(String name, String email, String phone, List<String> roles) {
        validateRequired(MessageConstants.USER_NAME, name);
        validateRequired(MessageConstants.USER_EMAIL, email);
        validateRequired(MessageConstants.USER_PHONE, phone);

        return User.builder()
                .name(name)
                .email(email)
                .phone(phone)
                .roles(roles == null ? List.of() : List.copyOf(roles))
                .build();
    }

    private static void validateRequired(String fieldName, String value) {
        if (value == null || value.isBlank()) {
            throw new InvalidUserException(fieldName + MessageConstants.REQUIRED_SUFFIX);
        }
    }

}
