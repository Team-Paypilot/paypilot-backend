package com.paypilot.backend.common.config;

import com.paypilot.backend.common.constant.ApplicationConstants;
import com.paypilot.backend.common.constant.OpenApiConstants;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI payPilotOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title(OpenApiConstants.PAYPILOT_API_TITLE)
                        .version(OpenApiConstants.API_VERSION_V1)
                        .description(OpenApiConstants.API_DESCRIPTION)
                        .contact(new Contact()
                                .name(OpenApiConstants.CONTACT_NAME)
                                .email(OpenApiConstants.CONTACT_EMAIL)))
                .components(new Components()
                        .addSecuritySchemes(ApplicationConstants.BEARER_AUTH, new SecurityScheme()
                                .name(ApplicationConstants.BEARER_AUTH)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme(ApplicationConstants.JWT_BEARER_SCHEME)
                                .bearerFormat(ApplicationConstants.JWT_BEARER_FORMAT)));
    }
}
