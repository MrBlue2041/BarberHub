
CREATE TABLE appointments (
    id BIGSERIAL PRIMARY KEY,

    barbershop_id BIGINT NOT NULL,
    barber_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,

    customer_name VARCHAR(120) NOT NULL,
    customer_phone VARCHAR(20) NOT NULL,

    start_at TIMESTAMPTZ NOT NULL,
    end_at TIMESTAMPTZ NOT NULL,

    price_at_booking NUMERIC(10, 2) NOT NULL,
    duration_minutes_at_booking INTEGER NOT NULL,

    status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_appointments_barbershop
        FOREIGN KEY (barbershop_id) REFERENCES barbershops(id),

    CONSTRAINT fk_appointments_barber
        FOREIGN KEY (barber_id) REFERENCES barbers(id),

    CONSTRAINT fk_appointments_service
        FOREIGN KEY (service_id) REFERENCES services(id),

    CONSTRAINT chk_appointments_price
        CHECK (price_at_booking >= 0),

    CONSTRAINT chk_appointments_duration
        CHECK (duration_minutes_at_booking > 0),

    CONSTRAINT chk_appointments_time
        CHECK (end_at > start_at),

    CONSTRAINT chk_appointments_status
        CHECK (status IN (
            'SCHEDULED',
            'CONFIRMED',
            'COMPLETED',
            'CANCELLED',
            'NO_SHOW'
        ))
);

CREATE INDEX idx_appointments_barber_start
    ON appointments (barber_id, start_at);

CREATE INDEX idx_appointments_barbershop_start
    ON appointments (barbershop_id, start_at);

CREATE INDEX idx_appointments_service
    ON appointments (service_id);
