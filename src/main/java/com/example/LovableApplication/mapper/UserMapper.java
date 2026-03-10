package com.example.LovableApplication.mapper;

import com.example.LovableApplication.dto.auth.SignupRequest;
import com.example.LovableApplication.dto.auth.UserProfileResponse;
import com.example.LovableApplication.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);

    UserProfileResponse toUserProfileResponse(User user);

}
