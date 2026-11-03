
package com.mrblue.BarberHub.barberbarbershop.controller;

import com.mrblue.BarberHub.barberbarbershop.dto.BarberBarbershopRequest;
import com.mrblue.BarberHub.barberbarbershop.dto.BarberBarbershopResponse;
import com.mrblue.BarberHub.barberbarbershop.dto.BarberBarbershopUpdateRequest;
import com.mrblue.BarberHub.barberbarbershop.entity.BarberBarbershop;
import com.mrblue.BarberHub.barberbarbershop.service.BarberBarbershopService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/barber-barbershops")
public class BarberBarbershopController {

    final BarberBarbershopService barberBarbershopService;

    public BarberBarbershopController(BarberBarbershopService barberBarbershopService) {
        this.barberBarbershopService = barberBarbershopService;
    }

    @PostMapping
    public ResponseEntity<BarberBarbershopResponse> insert(
            @RequestBody BarberBarbershopRequest request) {

        BarberBarbershop association = barberBarbershopService.insert(
                request.barberId(),
                request.barbershopId(),
                request.commissionPercentage()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(barberBarbershopService.toResponse(association));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarberBarbershopResponse> findByID(@PathVariable Long id) {

        BarberBarbershop obj = barberBarbershopService.findByID(id);

        return ResponseEntity.ok(barberBarbershopService.toResponse(obj));
    }

    @GetMapping
    public ResponseEntity<List<BarberBarbershopResponse>> findAll() {

        List<BarberBarbershopResponse> obj =
                barberBarbershopService.findAll()
                        .stream()
                        .map(barberBarbershopService::toResponse)
                        .toList();

        return ResponseEntity.ok(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BarberBarbershopResponse> update(
            @PathVariable Long id,
            @RequestBody BarberBarbershopUpdateRequest request) {

        BarberBarbershop association = barberBarbershopService.update(
                id,
                request.commissionPercentage(),
                request.active()
        );

        return ResponseEntity.ok(barberBarbershopService.toResponse(association));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        barberBarbershopService.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
