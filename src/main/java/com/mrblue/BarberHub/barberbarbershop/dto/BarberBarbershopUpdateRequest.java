package com.mrblue.BarberHub.barberbarbershop.dto;

import java.math.BigDecimal;

public record BarberBarbershopUpdateRequest(
        BigDecimal commissionPercentage,
        Boolean active
) {}