package com.paypilot.backend.user.mapper;

import com.paypilot.backend.user.dto.UserResponse;
import com.paypilot.backend.user.domain.User;
import com.paypilot.backend.common.constant.ApplicationConstants;
import org.mapstruct.Mapper;

@Mapper(componentModel = ApplicationConstants.MAPSTRUCT_SPRING_COMPONENT_MODEL)
public interface UserApplicationMapper {
    UserResponse toResponse(User user);
}
