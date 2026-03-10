package com.example.LovableApplication.dto.member;

import com.example.LovableApplication.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(
        Long userId,
        String username,
        String name,

        ProjectRole projectRole,
        Instant invitedAt
) {
}
