package com.mrblue.BarberHub.service.repository;

import com.mrblue.BarberHub.service.entity.BarbershopService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BarbershopServiceRepository extends JpaRepository<BarbershopService, Long> {
    List<BarbershopService> findByBarbershop_Id(Long barbershopId);

    Boolean existsByBarbershop_IdAndName(Long barbershopId, String name);

    Boolean existsByBarbershop_IdAndNameAndIdNot(
            Long barbershopId,
            String name,
            Long serviceId
    );
}
