package com.paypilot.backend.user.infrastructure.messaging.kafka;

import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.user.application.port.UserCreatedEventPort;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "paypilot.kafka.enabled", havingValue = "false", matchIfMissing = true)
public class NoOpUserCreatedEventPublisher implements UserCreatedEventPort {
    @Override
    public void publishUserCreatedEvent(User user) {
        // Kafka is disabled for this runtime. Enable paypilot.kafka.enabled to publish events.
    }
}
