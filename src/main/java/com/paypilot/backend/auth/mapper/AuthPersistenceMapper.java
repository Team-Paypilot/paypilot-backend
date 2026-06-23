package com.paypilot.backend.auth.mapper;

import com.paypilot.backend.auth.domain.AuthAccount;
import com.paypilot.backend.auth.persistence.AuthAccountEntity;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface AuthPersistenceMapper {
    AuthAccountEntity toEntity(AuthAccount authAccount);

    AuthAccount toDomain(AuthAccountEntity authAccountEntity);
}
