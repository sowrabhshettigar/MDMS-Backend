package com.mdms.dto;

import com.mdms.entity.MeterStatus;
import java.math.BigDecimal;
import java.time.LocalDate;

public record MeterResponse(

    Long id,
    String meterNumber,

    Long ownerId,
    String ownerName,

    Long zoneId,
    String zoneName,

    MeterStatus status,
    BigDecimal lastReading,
    LocalDate installedDate,
    String tariffCategory

) {}