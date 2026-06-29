package com.paypilot.backend.user.infrastructure.messaging.kafka;

import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.user.infrastructure.messaging.kafka.UserCreatedEvent;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface UserEventMapper {
    UserCreatedEvent toUserCreatedEvent(User user);

    User toDomain(UserCreatedEvent event);
}
