package com.mrblue.BarberHub.appointment.dto;

import com.mrblue.BarberHub.appointment.entity.AppointmentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

public class AppointmentResponse {
    private Long id;

    private Long barbershopId;

    private Long barberId;
    private String barberName;

    private Long serviceId;
    private String serviceName;

    private String customerName;
    private String customerPhone;

    private OffsetDateTime startAt;
    private OffsetDateTime endAt;

    private BigDecimal priceAtBooking;
    private Integer durationMinutesAtBooking;

    private AppointmentStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public AppointmentResponse(Long id, Long barbershopId, Long barberId, String barberName, Long serviceId, String serviceName, String customerName, String customerPhone, OffsetDateTime startAt, OffsetDateTime endAt, BigDecimal priceAtBooking, Integer durationMinutesAtBooking, AppointmentStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.barbershopId = barbershopId;
        this.barberId = barberId;
        this.barberName = barberName;
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.startAt = startAt;
        this.endAt = endAt;
        this.priceAtBooking = priceAtBooking;
        this.durationMinutesAtBooking = durationMinutesAtBooking;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBarbershopId() {
        return barbershopId;
    }

    public void setBarbershopId(Long barbershopId) {
        this.barbershopId = barbershopId;
    }

    public Long getBarberId() {
        return barberId;
    }

    public void setBarberId(Long barberId) {
        this.barberId = barberId;
    }

    public String getBarberName() {
        return barberName;
    }

    public void setBarberName(String barberName) {
        this.barberName = barberName;
    }

    public Long getServiceId() {
        return serviceId;
    }

    public void setServiceId(Long serviceId) {
        this.serviceId = serviceId;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public OffsetDateTime getStartAt() {
        return startAt;
    }

    public void setStartAt(OffsetDateTime startAt) {
        this.startAt = startAt;
    }

    public OffsetDateTime getEndAt() {
        return endAt;
    }

    public void setEndAt(OffsetDateTime endAt) {
        this.endAt = endAt;
    }

    public BigDecimal getPriceAtBooking() {
        return priceAtBooking;
    }

    public void setPriceAtBooking(BigDecimal priceAtBooking) {
        this.priceAtBooking = priceAtBooking;
    }

    public Integer getDurationMinutesAtBooking() {
        return durationMinutesAtBooking;
    }

    public void setDurationMinutesAtBooking(Integer durationMinutesAtBooking) {
        this.durationMinutesAtBooking = durationMinutesAtBooking;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
