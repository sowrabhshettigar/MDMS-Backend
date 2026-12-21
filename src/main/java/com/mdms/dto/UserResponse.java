package com.mdms.dto;

import com.mdms.entity.UserRole;
import com.mdms.entity.UserStatus;

public record UserResponse(
        Long id,
        String name,
        String email,
        String Phone,
        UserRole role,
        UserStatus status,
        Long zoneId,
        String zoneName
    ) {
}
