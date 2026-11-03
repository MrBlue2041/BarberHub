package com.mrblue.BarberHub.barberbarbershop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record BarberBarbershopResponse(
    Long id,
    Long barberId,
    String barberName,
    Long barbershopId,
    String barbershopName,
    BigDecimal commissionPercentage,
    Boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
){}
