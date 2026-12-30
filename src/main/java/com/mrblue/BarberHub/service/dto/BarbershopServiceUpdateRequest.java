package com.mrblue.BarberHub.service.dto;

import java.math.BigDecimal;

public record BarbershopServiceUpdateRequest(
        String name,
        String description,
        BigDecimal price,
        Integer durationMinutes,
        Boolean active
) {
}
