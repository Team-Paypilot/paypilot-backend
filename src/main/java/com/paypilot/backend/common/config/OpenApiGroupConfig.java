package com.paypilot.backend.common.config;

import com.paypilot.backend.common.constant.ApplicationConstants;
import com.paypilot.backend.common.constant.OpenApiConstants;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiGroupConfig {
    @Bean
    public GroupedOpenApi allApiV1() {
        return GroupedOpenApi.builder()
                .group(OpenApiConstants.GROUP_ALL_V1)
                .pathsToMatch(ApplicationConstants.API_V1_PATTERN)
                .build();
    }

    @Bean
    public GroupedOpenApi userApiV1() {
        return GroupedOpenApi.builder()
                .group(OpenApiConstants.GROUP_USER_V1)
                .pathsToMatch(ApplicationConstants.USER_API_PATTERN)
                .build();
    }

    @Bean
    public GroupedOpenApi authApiV1() {
        return GroupedOpenApi.builder()
                .group(OpenApiConstants.GROUP_AUTH_V1)
                .pathsToMatch(ApplicationConstants.AUTH_API_PATTERN)
                .build();
    }
}
