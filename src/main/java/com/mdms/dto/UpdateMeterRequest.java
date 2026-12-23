package com.mdms.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record UpdateMeterRequest(

    @NotBlank(message = "Meter number is required")
    String meterNumber,

    @NotNull(message = "Owner ID is required")
    Long ownerId,

    @NotNull(message = "Zone ID is required")
    Long zoneId,

    @NotNull(message = "Installation date is required")
    @PastOrPresent(message = "Installation date cannot be in the future")
    LocalDate installedDate,

    @NotBlank(message = "Tariff category is required")
    String tariffCategory

) {}