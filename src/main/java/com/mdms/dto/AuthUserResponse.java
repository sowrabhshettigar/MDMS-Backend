package com.mdms.dto;

import com.mdms.entity.UserRole;

public record AuthUserResponse(
    Long id,
    String name,
    String email,
    UserRole role,
    Long zoneId,
    String zoneName
) {}