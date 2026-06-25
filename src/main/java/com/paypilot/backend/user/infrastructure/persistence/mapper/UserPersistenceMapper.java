package com.paypilot.backend.user.infrastructure.persistence.mapper;

import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.user.infrastructure.persistence.mongo.UserDocument;
import com.paypilot.backend.user.infrastructure.persistence.jpa.UserEntity;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface UserPersistenceMapper {
    UserEntity toEntity(User user);

    UserDocument toDocument(User user);

    User toDomain(UserEntity userEntity);

    User toDomain(UserDocument userDocument);
}
