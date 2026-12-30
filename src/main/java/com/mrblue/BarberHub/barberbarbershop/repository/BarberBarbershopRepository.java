package com.mrblue.BarberHub.barberbarbershop.repository;

import com.mrblue.BarberHub.barber.entity.Barber;
import com.mrblue.BarberHub.barberbarbershop.entity.BarberBarbershop;
import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BarberBarbershopRepository extends JpaRepository<BarberBarbershop, Long> {
    boolean existsByBarberIdAndBarbershopId(Long barberId, Long barbershopId);
    List<BarberBarbershop> findByBarbershopId(Long barbershopId);
    List<BarberBarbershop> findByBarberId(Long barberId);
    Optional<BarberBarbershop> findByBarberAndBarbershop(Barber barber, Barbershop barbershop);
}
