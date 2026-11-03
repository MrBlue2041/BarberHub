package com.mrblue.BarberHub.barberbarbershop.service;

import com.mrblue.BarberHub.barberbarbershop.dto.BarberBarbershopResponse;
import com.mrblue.BarberHub.barberbarbershop.entity.BarberBarbershop;
import com.mrblue.BarberHub.barberbarbershop.repository.BarberBarbershopRepository;
import com.mrblue.BarberHub.barber.entity.Barber;
import com.mrblue.BarberHub.barber.repository.BarberRepository;
import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import com.mrblue.BarberHub.barbershop.repository.BarbershopRepository;
import com.mrblue.BarberHub.exception.ResourceNotFoundException;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BarberBarbershopService {

    private final BarberBarbershopRepository repository;
    private final BarberRepository barberRepository;
    private final BarbershopRepository barbershopRepository;

    public BarberBarbershopService(
            BarberBarbershopRepository repository,
            BarberRepository barberRepository,
            BarbershopRepository barbershopRepository) {

        this.repository = repository;
        this.barberRepository = barberRepository;
        this.barbershopRepository = barbershopRepository;
    }

    @Transactional
    public BarberBarbershop insert(
            Long barberId,
            Long barbershopId,
            BigDecimal commissionPercentage) {

        Barber barber = barberRepository.findById(barberId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Barbeiro não encontrado: " + barberId));

        Barbershop barbershop = barbershopRepository.findById(barbershopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Barbearia não encontrada: " + barbershopId));

        if (repository.existsByBarberIdAndBarbershopId(barberId, barbershopId)) {
            throw new IllegalArgumentException("Este barbeiro já está vinculado a esta barbearia.");
        }

        BarberBarbershop association = new BarberBarbershop(
                barber,
                barbershop,
                commissionPercentage,
                true
        );

        return repository.save(association);
    }

    public BarberBarbershop findByID(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vínculo não encontrado: " + id));
    }

    public List<BarberBarbershop> findAll() {
        return repository.findAll();
    }

    public List<BarberBarbershop> findByBarbershop(Long barbershopId) {

        if (!barbershopRepository.existsById(barbershopId)) {
            throw new ResourceNotFoundException("Barbearia não encontrada: " + barbershopId);
        }

        return repository.findByBarbershopId(barbershopId);
    }

    public List<BarberBarbershop> findByBarber(Long barberId) {
        if (!repository.existsById(barberId)) {
            throw new ResourceNotFoundException("Barbeiro não encontrado: " + barberId);
        }

        return repository.findByBarberId(barberId);
    }

    @Transactional
    public BarberBarbershop update(
            Long id,
            BigDecimal commissionPercentage,
            Boolean active) {

        BarberBarbershop association = findByID(id);

        association.setCommissionPercentage(commissionPercentage);
        association.setActive(active);

        return repository.save(association);
    }

    public void deleteById(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Vínculo não encontrado: " + id);
        }

        repository.deleteById(id);
    }

    public BarberBarbershopResponse toResponse(BarberBarbershop association) {

        return new BarberBarbershopResponse(
            association.getId(),
            association.getBarber().getId(),
            association.getBarber().getName(),
            association.getBarbershop().getId(),
            association.getBarbershop().getName(),
            association.getCommissionPercentage(),
            association.getActive(),
            association.getCreatedAt(),
            association.getUpdatedAt()
        );
    }
}