package com.paypilot.backend.user.infrastructure.controller;

import com.paypilot.backend.user.application.command.CreateUserCommand;
import com.paypilot.backend.user.application.command.CreateUserResult;
import com.paypilot.backend.user.infrastructure.dto.CreateUserRequest;
import com.paypilot.backend.user.infrastructure.dto.CreateUserResponse;
import com.paypilot.backend.user.infrastructure.dto.UserResponse;
import com.paypilot.backend.user.application.command.CreateUserService;
import com.paypilot.backend.user.application.query.GetAllUsersService;
import com.paypilot.backend.user.application.query.GetUserByIdService;
import com.paypilot.backend.user.application.query.UserQueryResult;
import com.paypilot.backend.common.constant.ApplicationConstants;
import com.paypilot.backend.common.constant.MessageConstants;
import com.paypilot.backend.common.response.ErrorResponse;
import com.paypilot.backend.common.response.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApplicationConstants.USER_API_BASE_PATH)
@Tag(name = "Users", description = "User command and query APIs")
public class UserController {
    private final CreateUserService createUserService;
    private final GetUserByIdService getUserByIdService;
    private final GetAllUsersService getAllUsersService;

    public UserController(
            CreateUserService createUserService,
            GetUserByIdService getUserByIdService,
            GetAllUsersService getAllUsersService
    ) {
        this.createUserService = createUserService;
        this.getUserByIdService = getUserByIdService;
        this.getAllUsersService = getAllUsersService;
    }

    @PostMapping
    @Operation(
            summary = "Create user",
            description = "Creates a user in the PostgreSQL write model and publishes a user-created event when Kafka is enabled.",
            security = @SecurityRequirement(name = ApplicationConstants.BEARER_AUTH)
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "User created successfully"),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid create user request",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Response<CreateUserResponse>> createUser(@Valid @RequestBody CreateUserRequest request) {
        CreateUserResult result = createUserService.createUser(toCommand(request));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new Response<>(
                        true,
                        MessageConstants.USER_CREATED_SUCCESSFULLY,
                        null,
                        new CreateUserResponse(result.userId()),
                        LocalDateTime.now()
                ));
    }

    @GetMapping(ApplicationConstants.ID_PATH)
    @Operation(
            summary = "Get user by ID",
            description = "Reads a user from the MongoDB read model.",
            security = @SecurityRequirement(name = ApplicationConstants.BEARER_AUTH)
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "User found"),
            @ApiResponse(
                    responseCode = "404",
                    description = "User not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    public ResponseEntity<Response<UserResponse>> getUserById(@PathVariable UUID id) {
        UserQueryResult user = getUserByIdService.getUserById(id);
        return ResponseEntity.ok(new Response<>(true, MessageConstants.USER_FOUND, null, toResponse(user), LocalDateTime.now()));
    }

    @GetMapping
    @Operation(
            summary = "Get all users",
            description = "Reads all users from the MongoDB read model.",
            security = @SecurityRequirement(name = ApplicationConstants.BEARER_AUTH)
    )
    @ApiResponse(responseCode = "200", description = "Users returned successfully")
    public ResponseEntity<Response<List<UserResponse>>> getAllUsers() {
        List<UserResponse> users = getAllUsersService.getAllUsers().stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(new Response<>(
                true,
                MessageConstants.USERS_RETURNED_SUCCESSFULLY,
                null,
                users,
                LocalDateTime.now()
        ));
    }

    private CreateUserCommand toCommand(CreateUserRequest request) {
        return new CreateUserCommand(
                request.name(),
                request.email(),
                request.phone(),
                request.roles()
        );
    }

    private UserResponse toResponse(UserQueryResult user) {
        return new UserResponse(
                user.id(),
                user.name(),
                user.email(),
                user.phone(),
                user.createdAt(),
                user.updatedAt(),
                user.roles()
        );
    }
}
