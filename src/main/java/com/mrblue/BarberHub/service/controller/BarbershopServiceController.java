
package com.mrblue.BarberHub.service.controller;

import com.mrblue.BarberHub.service.dto.BarbershopServiceRequest;
import com.mrblue.BarberHub.service.dto.BarbershopServiceUpdateRequest;
import com.mrblue.BarberHub.service.dto.BarbershopServiceResponse;
import com.mrblue.BarberHub.service.entity.BarbershopService;
import com.mrblue.BarberHub.service.service.BarbershopServiceService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/services")
public class BarbershopServiceController {

    private final BarbershopServiceService barbershopServiceService;

    public BarbershopServiceController(BarbershopServiceService barbershopServiceService) {
        this.barbershopServiceService = barbershopServiceService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BarbershopServiceResponse insert(@RequestBody BarbershopServiceRequest request) {

        return toResponse(
                barbershopServiceService.insert(
                        createServiceWithBarbershopId(request)
                )
        );
    }

    @GetMapping
    public List<BarbershopServiceResponse> findAll() {
        return barbershopServiceService.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{serviceId}")
    public BarbershopServiceResponse findById(
            @PathVariable Long serviceId
    ) {
        return toResponse(barbershopServiceService.findById(serviceId));
    }

    @GetMapping("/barbershop/{barbershopId}")
    public List<BarbershopServiceResponse> findByBarbershop(
            @PathVariable Long barbershopId
    ) {
        return barbershopServiceService.findByBarbershop(barbershopId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @PutMapping("/{serviceId}")
    public BarbershopServiceResponse update(
            @PathVariable Long serviceId,
            @RequestBody BarbershopServiceUpdateRequest request
    ) {
        return toResponse(barbershopServiceService.update(serviceId, request));
    }

    @DeleteMapping("/{serviceId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long serviceId) {
        barbershopServiceService.deleteById(serviceId);
    }

    private BarbershopServiceResponse toResponse(BarbershopService obj) {
        return new BarbershopServiceResponse(
                obj.getId(),
                obj.getBarbershop().getId(),
                obj.getName(),
                obj.getDescription(),
                obj.getPrice(),
                obj.getDurationMinutes(),
                obj.getActive(),
                obj.getCreatedAt(),
                obj.getUpdatedAt()
        );
    }

    private BarbershopService createServiceWithBarbershopId(BarbershopServiceRequest request) {
        BarbershopService obj = new BarbershopService();
        obj.setName(request.name());
        obj.setDescription(request.description());
        obj.setPrice(request.price());
        obj.setDurationMinutes(request.durationMinutes());

        com.mrblue.BarberHub.barbershop.entity.Barbershop barbershop =
                new com.mrblue.BarberHub.barbershop.entity.Barbershop();

        barbershop.setId(request.barbershopId());
        obj.setBarbershop(barbershop);

        return obj;
    }
}
