
package com.mrblue.BarberHub.service.service;

import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import com.mrblue.BarberHub.barbershop.repository.BarbershopRepository;
import com.mrblue.BarberHub.exception.ResourceNotFoundException;
import com.mrblue.BarberHub.service.dto.BarbershopServiceUpdateRequest;
import com.mrblue.BarberHub.service.entity.BarbershopService;
import com.mrblue.BarberHub.service.repository.BarbershopServiceRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BarbershopServiceService {

    private final BarbershopServiceRepository barbershopServiceRepository;
    private final BarbershopRepository barbershopRepository;

    public BarbershopServiceService(
            BarbershopServiceRepository barbershopServiceRepository,
            BarbershopRepository barbershopRepository
    ) {
        this.barbershopServiceRepository = barbershopServiceRepository;
        this.barbershopRepository = barbershopRepository;
    }

    public BarbershopService insert(BarbershopService obj) {

        if (obj.getBarbershop() == null ||
                obj.getBarbershop().getId() == null) {
            throw new IllegalArgumentException("Barbershop ID is required");
        }

        Long barbershopId = obj.getBarbershop().getId();

        Barbershop barbershop = barbershopRepository.findById(barbershopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Barbershop not found: " + barbershopId)
                );

        if (obj.getName() == null || obj.getName().isBlank()) {
            throw new IllegalArgumentException("Service name cannot be empty");
        }

        obj.setName(obj.getName().trim());

        boolean serviceExists = barbershopServiceRepository
                .existsByBarbershop_IdAndName(barbershopId, obj.getName());

        if (serviceExists) {
            throw new IllegalArgumentException("Service already exists: " + obj.getName());
        }

        if (obj.getPrice() == null ||
                obj.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative or null");
        }

        if (obj.getDurationMinutes() == null ||
                obj.getDurationMinutes() <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero");
        }

        obj.setBarbershop(barbershop);

        return barbershopServiceRepository.save(obj);
    }

    public BarbershopService findById(Long serviceId){

        return barbershopServiceRepository.findById(serviceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Service not found: " + serviceId)
                );
    }

    public List<BarbershopService> findAll(){
        return barbershopServiceRepository.findAll();
    }

    public List<BarbershopService> findByBarbershop(Long barbershopId){
        Barbershop barbershop = barbershopRepository.findById(barbershopId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Barbershop not found: " + barbershopId)
                );

        return barbershopServiceRepository.findByBarbershop_Id(barbershopId);
    }


    public BarbershopService update(Long serviceId, BarbershopServiceUpdateRequest request) {

        BarbershopService origin = findById(serviceId);

        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Service name cannot be empty");
        }

        boolean serviceExists =
                barbershopServiceRepository.existsByBarbershop_IdAndNameAndIdNot(
                        origin.getBarbershop().getId(),
                        request.name().trim(),
                        serviceId
                );

        if (serviceExists) {
            throw new IllegalArgumentException("Service name already exists");
        }

        if (request.price() == null ||
                request.price().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price cannot be negative or null");
        }

        if (request.durationMinutes() == null ||
                request.durationMinutes() <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero");
        }

        if (request.active() == null) {
            throw new IllegalArgumentException("Active status is required");
        }

        updateService(origin, request);

        return barbershopServiceRepository.save(origin);
    }


    public void updateService(
            BarbershopService origin,
            BarbershopServiceUpdateRequest request
    ) {
        origin.setName(request.name().trim());
        origin.setDescription(request.description());
        origin.setPrice(request.price());
        origin.setDurationMinutes(request.durationMinutes());
        origin.setActive(request.active());

    }

    public void deleteById(Long serviceId) {
        BarbershopService obj = findById(serviceId);
        obj.setActive(false);
        barbershopServiceRepository.save(obj);
    }
}


