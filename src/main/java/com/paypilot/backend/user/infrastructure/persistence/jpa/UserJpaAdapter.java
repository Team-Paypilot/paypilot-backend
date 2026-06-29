package com.paypilot.backend.user.infrastructure.persistence.jpa;

import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.user.application.port.UserWritePort;
import java.util.UUID;
import com.paypilot.backend.user.infrastructure.persistence.mapper.UserPersistenceMapper;
import org.springframework.stereotype.Component;

@Component
public class UserJpaAdapter implements UserWritePort {
    private final UserJpaRepo userJpaRepo;
    private final UserPersistenceMapper userPersistenceMapper;

    public UserJpaAdapter(UserJpaRepo userJpaRepo, UserPersistenceMapper userPersistenceMapper) {
        this.userJpaRepo = userJpaRepo;
        this.userPersistenceMapper = userPersistenceMapper;
    }

    @Override
    public User save(User user) {
        UserEntity entity = userPersistenceMapper.toEntity(user);
        return userPersistenceMapper.toDomain(userJpaRepo.save(entity));
    }

    public void deleteById(UUID userId) {
        userJpaRepo.deleteById(userId);
    }
}
