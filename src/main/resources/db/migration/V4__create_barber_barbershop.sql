CREATE TABLE barber_barbershop (
    id BIGSERIAL PRIMARY KEY,

    barber_id BIGINT NOT NULL,

    barbershop_id BIGINT NOT NULL,

    commission_percentage NUMERIC(5,2) NOT NULL DEFAULT 0,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_barber_barbershop UNIQUE (barber_id, barbershop_id),

    CONSTRAINT fk_barber_barbershop_barber FOREIGN KEY (barber_id) REFERENCES barbers(id),

    CONSTRAINT fk_barber_barbershop_barbershop FOREIGN KEY (barbershop_id) REFERENCES barbershops(id),

    CONSTRAINT chk_barber_barbershop_commission
            CHECK (commission_percentage >= 0 AND commission_percentage <= 100)
);