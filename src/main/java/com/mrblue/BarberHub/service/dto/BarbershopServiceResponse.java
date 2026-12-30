package com.mrblue.BarberHub.service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BarbershopServiceResponse(
        Long id,
        Long barbershopId,
        String name,
        String description,
        BigDecimal price,
        Integer durationMinutes,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
