package com.mdms.dto;

import com.mdms.entity.ZoneStatus;

public record ZoneResponse(
    Long id,
    String name,
    String location,
    String pincode,
    String description,
    Double latitude,
    Double longitude,
    ZoneStatus status
) {}