
package com.mrblue.BarberHub.barbershop.controller;

import com.mrblue.BarberHub.barberbarbershop.entity.BarberBarbershop;
import com.mrblue.BarberHub.barberbarbershop.service.BarberBarbershopService;
import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import com.mrblue.BarberHub.barbershop.service.BarbershopService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/barbershops")
public class BarbershopController {

    final BarbershopService barbershopService;
    final BarberBarbershopService barberBarbershopService;

    public BarbershopController(
            BarbershopService barbershopService,
            BarberBarbershopService barberBarbershopService) {
        this.barbershopService = barbershopService;
        this.barberBarbershopService = barberBarbershopService;
    }

    @PostMapping
    public ResponseEntity<Barbershop> insert(@RequestBody Barbershop barbershop) {
        barbershop = barbershopService.insert(barbershop);
        return ResponseEntity.status(HttpStatus.CREATED).body(barbershop);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Barbershop> findByID(@PathVariable Long id) {
        Barbershop barbershop = barbershopService.findByID(id);
        return ResponseEntity.ok(barbershop);
    }

    @GetMapping
    public ResponseEntity<List<Barbershop>> findAll() {
        List<Barbershop> barbershops = barbershopService.findAll();
        return ResponseEntity.ok(barbershops);
    }

    @GetMapping("/{barbershopId}/barbers")
    public ResponseEntity<List<BarberBarbershop>> findBarbers(
            @PathVariable Long barbershopId) {

        List<BarberBarbershop> obj =
                barberBarbershopService.findByBarbershop(barbershopId);

        return ResponseEntity.ok(obj);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Barbershop> update(
            @PathVariable Long id,
            @RequestBody Barbershop obj) {

        Barbershop barbershop = barbershopService.findByID(id);
        Barbershop updatedBarbershop = barbershopService.update(barbershop, obj);

        return ResponseEntity.ok(updatedBarbershop);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        barbershopService.findByID(id);
        barbershopService.deleteByID(id);

        return ResponseEntity.noContent().build();
    }
}
