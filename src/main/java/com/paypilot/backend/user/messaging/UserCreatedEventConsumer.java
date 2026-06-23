package com.paypilot.backend.user.messaging;

import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.user.mapper.UserEventMapper;
import com.paypilot.backend.user.mapper.UserPersistenceMapper;
import com.paypilot.backend.user.readmodel.UserMongoRepo;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "paypilot.kafka.enabled", havingValue = "true")
public class UserCreatedEventConsumer {
    private final UserMongoRepo userMongoRepo;
    private final UserEventMapper userEventMapper;
    private final UserPersistenceMapper userPersistenceMapper;

    public UserCreatedEventConsumer(
            UserMongoRepo userMongoRepo,
            UserEventMapper userEventMapper,
            UserPersistenceMapper userPersistenceMapper
    ) {
        this.userMongoRepo = userMongoRepo;
        this.userEventMapper = userEventMapper;
        this.userPersistenceMapper = userPersistenceMapper;
    }

    @KafkaListener(
            topics = UserKafkaProducer.USER_CREATED_TOPIC,
            groupId = "paypilot-user-projection",
            containerFactory = "userKafkaListenerContainerFactory"
    )
    public void consume(UserCreatedEvent event) {
        User user = userEventMapper.toDomain(event);
        userMongoRepo.save(userPersistenceMapper.toDocument(user));
    }
}
