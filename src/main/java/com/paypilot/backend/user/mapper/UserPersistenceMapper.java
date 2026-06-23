package com.paypilot.backend.user.mapper;

import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.user.readmodel.UserDocument;
import com.paypilot.backend.user.persistence.UserEntity;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface UserPersistenceMapper {
    UserEntity toEntity(User user);

    UserDocument toDocument(User user);

    User toDomain(UserEntity userEntity);

    User toDomain(UserDocument userDocument);
}
