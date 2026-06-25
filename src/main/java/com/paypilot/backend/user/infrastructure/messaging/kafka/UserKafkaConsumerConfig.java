package com.paypilot.backend.user.infrastructure.messaging.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@EnableKafka
@Configuration
@ConditionalOnProperty(name = "paypilot.kafka.enabled", havingValue = "true")
public class UserKafkaConsumerConfig {
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, UserCreatedEvent> userKafkaListenerContainerFactory(
            ConsumerFactory<String, UserCreatedEvent> consumerFactory
    ) {
        ConcurrentKafkaListenerContainerFactory<String, UserCreatedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        factory.setCommonErrorHandler(new DefaultErrorHandler(new FixedBackOff(1_000L, 3L)));
        return factory;
    }

    @Bean
    public NewTopic userCreatedTopic() {
        return TopicBuilder.name(UserKafkaProducer.USER_CREATED_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }
}
