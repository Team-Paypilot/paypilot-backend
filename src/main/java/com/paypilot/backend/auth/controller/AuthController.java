package com.paypilot.backend.auth.controller;

import com.paypilot.backend.auth.dto.LoginRequest;
import com.paypilot.backend.auth.dto.RegisterRequest;
import com.paypilot.backend.auth.dto.AuthTokenResponse;
import com.paypilot.backend.auth.service.LoginService;
import com.paypilot.backend.auth.service.RegisterService;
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
    public ResponseEntity<Response<AuthTokenResponse>> register(@Valid @RequestBody RegisterRequest command) {
        AuthTokenResponse response = registerService.register(command);
        return ResponseEntity.ok(new Response<>(true, MessageConstants.ACCOUNT_REGISTERED_SUCCESSFULLY, null, response, LocalDateTime.now()));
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
    public ResponseEntity<Response<AuthTokenResponse>> login(@Valid @RequestBody LoginRequest command) {
        AuthTokenResponse response = loginService.login(command);
        return ResponseEntity.ok(new Response<>(
                true,
                MessageConstants.LOGIN_SUCCESSFUL,
                null,
                response,
                LocalDateTime.now()
        ));
    }
}
