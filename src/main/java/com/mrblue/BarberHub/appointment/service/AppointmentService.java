package com.mrblue.BarberHub.appointment.service;

import com.mrblue.BarberHub.appointment.dto.AppointmentRequest;
import com.mrblue.BarberHub.appointment.dto.AppointmentResponse;
import com.mrblue.BarberHub.appointment.entity.Appointment;
import com.mrblue.BarberHub.appointment.entity.AppointmentStatus;
import com.mrblue.BarberHub.appointment.repository.AppointmentRepository;
import com.mrblue.BarberHub.barber.entity.Barber;
import com.mrblue.BarberHub.barber.repository.BarberRepository;
import com.mrblue.BarberHub.barberbarbershop.entity.BarberBarbershop;
import com.mrblue.BarberHub.barberbarbershop.repository.BarberBarbershopRepository;
import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import com.mrblue.BarberHub.barbershop.repository.BarbershopRepository;
import com.mrblue.BarberHub.exception.ResourceNotFoundException;
import com.mrblue.BarberHub.service.entity.BarbershopService;
import com.mrblue.BarberHub.service.repository.BarbershopServiceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Objects;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final BarbershopRepository barbershopRepository;
    private final BarberRepository barberRepository;
    private final BarbershopServiceRepository serviceRepository;
    private final BarberBarbershopRepository barberBarbershopRepository;

    public AppointmentService(AppointmentRepository appointmentRepository, BarbershopRepository barbershopRepository, BarberRepository barberRepository, BarbershopServiceRepository serviceRepository, BarberBarbershopRepository barberBarbershopRepository) {
        this.appointmentRepository = appointmentRepository;
        this.barbershopRepository = barbershopRepository;
        this.barberRepository = barberRepository;
        this.serviceRepository = serviceRepository;
        this.barberBarbershopRepository = barberBarbershopRepository;
    }

    private AppointmentResponse toResponse(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getBarbershop().getId(),
                appointment.getBarber().getId(),
                appointment.getBarber().getName(),
                appointment.getService().getId(),
                appointment.getService().getName(),
                appointment.getCustomerName(),
                appointment.getCustomerPhone(),
                appointment.getStartAt(),
                appointment.getEndAt(),
                appointment.getPriceAtBooking(),
                appointment.getDurationMinutesAtBooking(),
                appointment.getStatus(),
                appointment.getCreatedAt(),
                appointment.getUpdatedAt()
        );
    }

    @Transactional
    public AppointmentResponse create(AppointmentRequest request){
        Barbershop barbershop = barbershopRepository.findById(request.getBarbershopId())
                .orElseThrow(() -> new ResourceNotFoundException("Barbearia não encontrada: " + request.getBarbershopId()));

        if (!Boolean.TRUE.equals(barbershop.getActive())) {
            throw new IllegalArgumentException(
                    "Não é possível realizar agendamentos em uma barbearia inativa."
            );
        }

        Barber barber = barberRepository.findById(request.getBarberId())
                .orElseThrow(() -> new ResourceNotFoundException("Barbeiro não encontrado: " + request.getBarberId()));

        if (!Boolean.TRUE.equals(barber.getActive())) {
            throw new IllegalArgumentException(
                    "Não é possível agendar com um barbeiro inativo."
            );
        }

        BarbershopService service = serviceRepository.findById(request.getServiceId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Serviço não encontrado: " + request.getServiceId()
                        )
                );

        if (!Boolean.TRUE.equals(service.getActive())) {
            throw new IllegalArgumentException(
                    "Não é possível agendar um serviço inativo."
            );
        }

        BarberBarbershop relationship = barberBarbershopRepository
                .findByBarberAndBarbershop(barber, barbershop)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Barbeiro não está vinculado a esta barbearia."
                        )
                );

        if (!Boolean.TRUE.equals(relationship.getActive())) {
            throw new IllegalArgumentException(
                    "Este barbeiro não está ativo nesta barbearia."
            );
        }

        if(!Objects.equals(service.getBarbershop().getId(), barbershop.getId())){
            throw new ResourceNotFoundException("Serviço não pertence a esta barbearia.");
        }

        if (request.getStartAt().isBefore(OffsetDateTime.now())) {
            throw new IllegalArgumentException(
                    "Não é possível realizar agendamentos no passado."
            );
        }

        OffsetDateTime endAt = request.getStartAt().plusMinutes(service.getDurationMinutes());

        if (appointmentRepository.existConflictHours(barber, request.getStartAt(), endAt)) {
            throw new ResourceNotFoundException("Este barbeiro já possui um agendamento neste horário.");
        }

        Appointment appointment = appointmentRepository.save(new Appointment(null, barbershop, barber, service, request.getCustomerName(), request.getCustomerPhone(), request.getStartAt(), endAt, AppointmentStatus.SCHEDULED, service.getPrice(), service.getDurationMinutes()));

        return toResponse(appointment);
    }
}
