package com.mrblue.BarberHub.barberbarbershop.dto;

import java.math.BigDecimal;

public record BarberBarbershopRequest(
        Long barberId,
        Long barbershopId,
        BigDecimal commissionPercentage
) {}