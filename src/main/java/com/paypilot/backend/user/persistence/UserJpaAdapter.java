package com.paypilot.backend.user.persistence;

import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.user.port.UserWritePort;
import java.util.UUID;
import com.paypilot.backend.user.mapper.UserPersistenceMapper;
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
