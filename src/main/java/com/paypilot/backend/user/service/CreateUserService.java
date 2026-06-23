package com.paypilot.backend.user.service;

import com.paypilot.backend.common.constant.MessageConstants;
import com.paypilot.backend.user.dto.CreateUserRequest;
import com.paypilot.backend.user.dto.CreateUserResponse;
import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.user.exception.InvalidUserException;
import com.paypilot.backend.user.domain.service.UserCreationDomainService;
import com.paypilot.backend.user.port.UserCreatedEventPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class CreateUserService {
    private final UserCreationDomainService userCreationDomainService;
    private final UserCreatedEventPort userCreatedEventPort;

    public CreateUserService(
            UserCreationDomainService userCreationDomainService,
            UserCreatedEventPort userCreatedEventPort
    ) {
        this.userCreationDomainService = userCreationDomainService;
        this.userCreatedEventPort = userCreatedEventPort;
    }

    @Transactional
    public CreateUserResponse createUser(CreateUserRequest request) {
        if (request == null) {
            throw new InvalidUserException(MessageConstants.USER_COMMAND_REQUIRED);
        }

        User user = User.create(
                request.name(),
                request.email(),
                request.phone(),
                request.roles()
        );
        User savedUser = userCreationDomainService.save(user);

        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                userCreatedEventPort.publishUserCreatedEvent(savedUser);
            }
        });

        return new CreateUserResponse(savedUser.getId());
    }
}
