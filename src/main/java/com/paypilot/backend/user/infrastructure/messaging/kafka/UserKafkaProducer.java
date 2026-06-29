package com.paypilot.backend.user.infrastructure.messaging.kafka;

import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.user.application.port.UserCreatedEventPort;
import com.paypilot.backend.user.infrastructure.messaging.kafka.UserEventMapper;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "paypilot.kafka.enabled", havingValue = "true")
public class UserKafkaProducer implements UserCreatedEventPort {
    public static final String USER_CREATED_TOPIC = "user-created-topic";

    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;
    private final UserEventMapper userEventMapper;

    public UserKafkaProducer(KafkaTemplate<String, UserCreatedEvent> kafkaTemplate, UserEventMapper userEventMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.userEventMapper = userEventMapper;
    }

    @Override
    public void publishUserCreatedEvent(User user) {
        UserCreatedEvent event = userEventMapper.toUserCreatedEvent(user);
        kafkaTemplate.send(USER_CREATED_TOPIC, event.getId().toString(), event);
    }
}
