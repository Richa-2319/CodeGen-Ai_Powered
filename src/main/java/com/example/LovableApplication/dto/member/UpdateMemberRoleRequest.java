package com.example.LovableApplication.dto.member;

import com.example.LovableApplication.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(
        @NotNull ProjectRole role) {
}
