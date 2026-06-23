package com.paypilot.backend.common.constant;

public final class ApplicationConstants {
    public static final String DEFAULT_USER_ROLE = "USER";
    public static final String BEARER_TOKEN_TYPE = "Bearer";
    public static final String BEARER_AUTH = "bearerAuth";
    public static final String ROLE_PREFIX = "ROLE_";
    public static final String JWT_ROLES_CLAIM = "roles";
    public static final String JWT_ACCOUNT_ID_CLAIM = "accountId";
    public static final String JWT_HMAC_ALGORITHM = "HmacSHA256";
    public static final String JWT_BEARER_SCHEME = "bearer";
    public static final String JWT_BEARER_FORMAT = "JWT";
    public static final String MAPSTRUCT_SPRING_COMPONENT_MODEL = "spring";

    public static final String API_V1_PATTERN = "/api/v1/**";
    public static final String AUTH_API_PATTERN = "/api/v1/auth/**";
    public static final String AUTH_API_BASE_PATH = "/api/v1/auth";
    public static final String AUTH_REGISTER_PATH = "/register";
    public static final String AUTH_LOGIN_PATH = "/login";
    public static final String USER_API_PATTERN = "/api/v1/users/**";
    public static final String USER_API_BASE_PATH = "/api/v1/users";
    public static final String ID_PATH = "/{id}";

    public static final String SWAGGER_UI_HTML = "/swagger-ui.html";
    public static final String SWAGGER_UI_PATTERN = "/swagger-ui/**";
    public static final String OPEN_API_DOCS = "/v3/api-docs";
    public static final String OPEN_API_DOCS_PATTERN = "/v3/api-docs/**";

    private ApplicationConstants() {
    }
}
