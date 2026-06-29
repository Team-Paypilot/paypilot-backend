package com.paypilot.backend.auth.infrastructure.persistence.jpa;

import com.paypilot.backend.auth.domain.model.AuthAccount;
import com.paypilot.backend.auth.infrastructure.persistence.jpa.AuthAccountEntity;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface AuthPersistenceMapper {
    AuthAccountEntity toEntity(AuthAccount authAccount);

    AuthAccount toDomain(AuthAccountEntity authAccountEntity);
}
