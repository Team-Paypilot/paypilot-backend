package com.paypilot.backend.user.domain.service;

import com.paypilot.backend.user.domain.model.User;
import java.util.List;

public class UserCreationDomainService {
    public User create(String name, String email, String phone, List<String> roles) {
        return User.create(name, email, phone, roles);
    }
}
