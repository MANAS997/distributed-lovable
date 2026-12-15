package com.example.account_service.mapper;

import com.example.account_service.dto.auth.SignupRequest;
import com.example.account_service.dto.auth.UserProfileResponse;

import com.example.common_lib.dto.UserDto;

import com.example.account_service.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);


    UserProfileResponse toUserProfileResponse(User user);

    UserDto toUserDto(User user);

}
