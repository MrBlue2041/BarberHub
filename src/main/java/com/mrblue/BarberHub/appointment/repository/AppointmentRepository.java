package com.mrblue.BarberHub.appointment.repository;

import com.mrblue.BarberHub.appointment.entity.Appointment;
import com.mrblue.BarberHub.barber.entity.Barber;
import com.mrblue.BarberHub.barbershop.entity.Barbershop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByBarber(Barber barber);
    List<Appointment> findByBarbershop(Barbershop barbershop);

    @Query("""
        SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END
        FROM Appointment u
        WHERE u.startAt < :end
        AND u.endAt > :start
        AND u.status <> com.mrblue.BarberHub.appointment.entity.AppointmentStatus.CANCELLED
        AND u.barber = :barber
        """)
    boolean existConflictHours(
            @Param("barber") Barber barber,
            @Param("start") OffsetDateTime startAt,
            @Param("end") OffsetDateTime endAt
    );
}
