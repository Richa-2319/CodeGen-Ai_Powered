package com.example.LovableApplication.service;

import com.example.LovableApplication.dto.auth.UserProfileResponse;

public interface UserService {
     UserProfileResponse getProfile(Long userId);
}
