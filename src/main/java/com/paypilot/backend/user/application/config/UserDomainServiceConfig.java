package com.paypilot.backend.user.application.config;

import com.paypilot.backend.user.domain.service.UserCreationDomainService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserDomainServiceConfig {
    @Bean
    public UserCreationDomainService userCreationDomainService() {
        return new UserCreationDomainService();
    }
}
