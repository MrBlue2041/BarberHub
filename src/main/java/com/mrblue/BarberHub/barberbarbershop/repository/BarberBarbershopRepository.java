package com.mrblue.BarberHub.barberbarbershop.repository;

import com.mrblue.BarberHub.barberbarbershop.entity.BarberBarbershop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BarberBarbershopRepository extends JpaRepository<BarberBarbershop, Long> {
    boolean existsByBarberIdAndBarbershopId(Long barberId, Long barbershopId);
    List<BarberBarbershop> findByBarbershopId(Long barbershopId);

    List<BarberBarbershop> findByBarberId(Long barberId);
}
