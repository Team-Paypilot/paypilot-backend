package com.paypilot.backend.user.application.command;

import com.paypilot.backend.common.constant.MessageConstants;
import com.paypilot.backend.user.domain.exception.InvalidUserException;
import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.user.application.port.UserCreatedEventPort;
import com.paypilot.backend.user.application.port.UserWritePort;
import com.paypilot.backend.user.domain.service.UserCreationDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
public class CreateUserService {
    private final UserCreationDomainService userCreationDomainService;
    private final UserWritePort userWritePort;
    private final UserCreatedEventPort userCreatedEventPort;

    public CreateUserService(
            UserCreationDomainService userCreationDomainService,
            UserWritePort userWritePort,
            UserCreatedEventPort userCreatedEventPort
    ) {
        this.userCreationDomainService = userCreationDomainService;
        this.userWritePort = userWritePort;
        this.userCreatedEventPort = userCreatedEventPort;
    }

    @Transactional
    public CreateUserResult createUser(CreateUserCommand command) {
        if (command == null) {
            throw new InvalidUserException(MessageConstants.USER_COMMAND_REQUIRED);
        }

        User user = userCreationDomainService.create(
                command.name(),
                command.email(),
                command.phone(),
                command.roles()
        );
        User savedUser = userWritePort.save(user);

        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                userCreatedEventPort.publishUserCreatedEvent(savedUser);
            }
        });

        return new CreateUserResult(savedUser.getId());
    }
}
