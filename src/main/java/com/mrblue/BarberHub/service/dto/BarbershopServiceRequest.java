package com.mrblue.BarberHub.service.dto;

import java.math.BigDecimal;

public record BarbershopServiceRequest (
        Long barbershopId,
        String name,
        String description,
        BigDecimal price,
        Integer durationMinutes
) {}
