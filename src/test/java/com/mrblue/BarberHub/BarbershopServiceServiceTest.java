
package com.mrblue.BarberHub;

import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import com.mrblue.BarberHub.barbershop.repository.BarbershopRepository;
import com.mrblue.BarberHub.exception.ResourceNotFoundException;
import com.mrblue.BarberHub.service.dto.BarbershopServiceUpdateRequest;
import com.mrblue.BarberHub.service.entity.BarbershopService;
import com.mrblue.BarberHub.service.repository.BarbershopServiceRepository;

import com.mrblue.BarberHub.service.service.BarbershopServiceService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BarbershopServiceServiceTest {

    @Mock
    private BarbershopServiceRepository barbershopServiceRepository;

    @Mock
    private BarbershopRepository barbershopRepository;

    @InjectMocks
    private BarbershopServiceService service;

    private Barbershop barbershop;
    private BarbershopService barbershopService;

    @BeforeEach
    void setUp() {
        barbershop = new Barbershop();
        barbershop.setId(1L);

        barbershopService = new BarbershopService();
        barbershopService.setId(1L);
        barbershopService.setBarbershop(barbershop);
        barbershopService.setName("Corte masculino");
        barbershopService.setDescription("Corte tradicional");
        barbershopService.setPrice(new BigDecimal("45.00"));
        barbershopService.setDurationMinutes(40);
        barbershopService.setActive(true);
    }

    @Test
    void insertShouldSaveServiceSuccessfully() {
        when(barbershopRepository.findById(1L))
                .thenReturn(Optional.of(barbershop));

        when(barbershopServiceRepository
                .existsByBarbershop_IdAndName(1L, "Corte masculino"))
                .thenReturn(false);

        when(barbershopServiceRepository.save(barbershopService))
                .thenReturn(barbershopService);

        BarbershopService result = service.insert(barbershopService);

        assertNotNull(result);
        assertEquals("Corte masculino", result.getName());
        verify(barbershopServiceRepository).save(barbershopService);
    }

    @Test
    void insertShouldThrowWhenBarbershopDoesNotExist() {
        when(barbershopRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.insert(barbershopService));

        verify(barbershopServiceRepository, never()).save(any());
    }

    @Test
    void insertShouldThrowWhenNameIsEmpty() {
        barbershopService.setName(" ");

        assertThrows(IllegalArgumentException.class,
                () -> service.insert(barbershopService));
    }

    @Test
    void insertShouldThrowWhenServiceAlreadyExists() {
        when(barbershopRepository.findById(1L))
                .thenReturn(Optional.of(barbershop));

        when(barbershopServiceRepository
                .existsByBarbershop_IdAndName(1L, "Corte masculino"))
                .thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> service.insert(barbershopService));
    }

    @Test
    void insertShouldThrowWhenPriceIsNegative() {
        barbershopService.setPrice(new BigDecimal("-10.00"));

        when(barbershopRepository.findById(1L))
                .thenReturn(Optional.of(barbershop));

        assertThrows(IllegalArgumentException.class,
                () -> service.insert(barbershopService));
    }

    @Test
    void insertShouldThrowWhenDurationIsInvalid() {
        barbershopService.setDurationMinutes(0);

        when(barbershopRepository.findById(1L))
                .thenReturn(Optional.of(barbershop));

        assertThrows(IllegalArgumentException.class,
                () -> service.insert(barbershopService));
    }

    @Test
    void findByIdShouldReturnService() {
        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        BarbershopService result = service.findById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void findByIdShouldThrowWhenServiceDoesNotExist() {
        when(barbershopServiceRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.findById(99L));
    }

    @Test
    void findAllShouldReturnServices() {
        when(barbershopServiceRepository.findAll())
                .thenReturn(List.of(barbershopService));

        List<BarbershopService> result = service.findAll();

        assertEquals(1, result.size());
    }

    @Test
    void findByBarbershopShouldReturnServices() {
        when(barbershopRepository.findById(1L))
                .thenReturn(Optional.of(barbershop));

        when(barbershopServiceRepository.findByBarbershop_Id(1L))
                .thenReturn(List.of(barbershopService));

        List<BarbershopService> result = service.findByBarbershop(1L);

        assertEquals(1, result.size());
    }

    @Test
    void findByBarbershopShouldThrowWhenBarbershopDoesNotExist() {
        when(barbershopRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.findByBarbershop(99L));
    }

    @Test
    void updateShouldUpdateServiceSuccessfully() {
        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        when(barbershopServiceRepository
                .existsByBarbershop_IdAndNameAndIdNot(
                        1L, "Corte premium", 1L))
                .thenReturn(false);

        when(barbershopServiceRepository.save(any(BarbershopService.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        BarbershopServiceUpdateRequest request =
                new BarbershopServiceUpdateRequest(
                        "Corte premium",
                        "Corte completo",
                        new BigDecimal("55.00"),
                        50,
                        true
                );

        BarbershopService result = service.update(1L, request);

        assertEquals("Corte premium", result.getName());
        assertEquals(new BigDecimal("55.00"), result.getPrice());
        assertEquals(50, result.getDurationMinutes());
        assertTrue(result.getActive());
    }

    @Test
    void updateShouldThrowWhenNameIsEmpty() {
        BarbershopServiceUpdateRequest request =
                new BarbershopServiceUpdateRequest(
                        " ",
                        "Descrição",
                        new BigDecimal("50.00"),
                        40,
                        true
                );

        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        assertThrows(IllegalArgumentException.class,
                () -> service.update(1L, request));
    }

    @Test
    void updateShouldThrowWhenNameAlreadyExists() {
        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        when(barbershopServiceRepository
                .existsByBarbershop_IdAndNameAndIdNot(
                        1L, "Corte premium", 1L))
                .thenReturn(true);

        BarbershopServiceUpdateRequest request =
                new BarbershopServiceUpdateRequest(
                        "Corte premium",
                        "Descrição",
                        new BigDecimal("50.00"),
                        40,
                        true
                );

        assertThrows(IllegalArgumentException.class,
                () -> service.update(1L, request));
    }

    @Test
    void updateShouldThrowWhenPriceIsNegative() {
        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        BarbershopServiceUpdateRequest request =
                new BarbershopServiceUpdateRequest(
                        "Corte",
                        "Descrição",
                        new BigDecimal("-10.00"),
                        40,
                        true
                );

        assertThrows(IllegalArgumentException.class,
                () -> service.update(1L, request));
    }

    @Test
    void updateShouldThrowWhenDurationIsInvalid() {
        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        BarbershopServiceUpdateRequest request =
                new BarbershopServiceUpdateRequest(
                        "Corte",
                        "Descrição",
                        new BigDecimal("50.00"),
                        0,
                        true
                );

        assertThrows(IllegalArgumentException.class,
                () -> service.update(1L, request));
    }

    @Test
    void deleteByIdShouldDeactivateService() {
        when(barbershopServiceRepository.findById(1L))
                .thenReturn(Optional.of(barbershopService));

        when(barbershopServiceRepository.save(barbershopService))
                .thenReturn(barbershopService);

        service.deleteById(1L);

        assertFalse(barbershopService.getActive());
        verify(barbershopServiceRepository).save(barbershopService);
    }

    @Test
    void deleteByIdShouldThrowWhenServiceDoesNotExist() {
        when(barbershopServiceRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> service.deleteById(99L));

        verify(barbershopServiceRepository, never()).save(any());
    }
}
