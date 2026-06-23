package com.paypilot.backend.user.readmodel;

import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.user.port.UserReadPort;
import com.paypilot.backend.user.mapper.UserPersistenceMapper;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class UserMongoReadAdapter implements UserReadPort {
    private final UserMongoRepo userMongoRepo;
    private final UserPersistenceMapper userPersistenceMapper;

    public UserMongoReadAdapter(UserMongoRepo userMongoRepo, UserPersistenceMapper userPersistenceMapper) {
        this.userMongoRepo = userMongoRepo;
        this.userPersistenceMapper = userPersistenceMapper;
    }

    @Override
    public Optional<User> findUserById(UUID userId) {
        return userMongoRepo.findById(userId)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public List<User> findAllUsers() {
        return userMongoRepo.findAll().stream()
                .map(userPersistenceMapper::toDomain)
                .toList();
    }
}
