package com.paypilot.backend.user.application.mapper;

import com.paypilot.backend.user.application.query.UserQueryResult;
import com.paypilot.backend.user.domain.model.User;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface UserApplicationMapper {
    UserQueryResult toQueryResult(User user);
}
