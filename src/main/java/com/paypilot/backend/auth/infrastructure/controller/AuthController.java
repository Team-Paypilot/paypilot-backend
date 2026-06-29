package com.paypilot.backend.auth.infrastructure.controller;

import com.paypilot.backend.auth.application.command.AuthTokenResult;
import com.paypilot.backend.auth.application.command.LoginCommand;
import com.paypilot.backend.auth.infrastructure.dto.LoginRequest;
import com.paypilot.backend.auth.application.command.RegisterCommand;
import com.paypilot.backend.auth.infrastructure.dto.RegisterRequest;
import com.paypilot.backend.auth.infrastructure.dto.AuthTokenResponse;
import com.paypilot.backend.auth.application.command.LoginService;
import com.paypilot.backend.auth.application.command.RegisterService;
import com.paypilot.backend.common.constant.ApplicationConstants;
import com.paypilot.backend.common.constant.MessageConstants;
import com.paypilot.backend.common.response.ErrorResponse;
import com.paypilot.backend.common.response.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApplicationConstants.AUTH_API_BASE_PATH)
@Tag(name = "Authentication", description = "Registration and JWT login APIs")
public class AuthController {
    private final RegisterService registerService;
    private final LoginService loginService;

    public AuthController(RegisterService registerService, LoginService loginService) {
        this.registerService = registerService;
        this.loginService = loginService;
    }

    @PostMapping(ApplicationConstants.AUTH_REGISTER_PATH)
    @Operation(summary = "Register account", description = "Creates an auth account and returns a JWT access token.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Account registered successfully"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid registration request",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Account already exists",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Response<AuthTokenResponse>> register(@Valid @RequestBody RegisterRequest request) {
        AuthTokenResult response = registerService.register(toCommand(request));
        return ResponseEntity.ok(new Response<>(
                true,
                MessageConstants.ACCOUNT_REGISTERED_SUCCESSFULLY,
                null,
                toResponse(response),
                LocalDateTime.now()
        ));
    }

    @PostMapping(ApplicationConstants.AUTH_LOGIN_PATH)
    @Operation(summary = "Login", description = "Authenticates an account and returns a JWT access token.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login successful"),
            @ApiResponse(
                    responseCode = "401",
                    description = "Invalid credentials",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Response<AuthTokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        AuthTokenResult response = loginService.login(toCommand(request));
        return ResponseEntity.ok(new Response<>(
                true,
                MessageConstants.LOGIN_SUCCESSFUL,
                null,
                toResponse(response),
                LocalDateTime.now()
        ));
    }

    private RegisterCommand toCommand(RegisterRequest request) {
        return new RegisterCommand(request.email(), request.password(), request.roles());
    }

    private LoginCommand toCommand(LoginRequest request) {
        return new LoginCommand(request.email(), request.password());
    }

    private AuthTokenResponse toResponse(AuthTokenResult result) {
        return new AuthTokenResponse(result.accessToken(), result.tokenType(), result.expiresAt());
    }
}
