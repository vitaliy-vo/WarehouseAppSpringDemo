package com.example.Warehourse.mapper;

import com.example.Warehourse.dto.request.UserRequest;
import com.example.Warehourse.dto.response.UserResponse;
import com.example.Warehourse.infrastructure.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserResponse toUserResponce(UserEntity user);

    List<UserResponse> toUserResponseList(List<UserEntity> users);

    UserEntity toUserEntity(UserRequest userRequest);

    List<UserEntity> toUserEntityList(List<UserRequest> users);
}
