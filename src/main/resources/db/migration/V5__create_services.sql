CREATE TABLE services (
    id BIGSERIAL PRIMARY KEY,
    barbershop_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    price NUMERIC(10,2) NOT NULL,
    duration_minutes INTEGER NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_services_barbershop
        FOREIGN KEY (barbershop_id)
        REFERENCES barbershops(id),

    CONSTRAINT uk_services_barbershop_name
        UNIQUE (barbershop_id, name),

    CONSTRAINT chk_services_price
        CHECK (price >= 0),

    CONSTRAINT chk_services_duration
        CHECK (duration_minutes > 0)
);