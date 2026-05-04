CREATE TABLE preferencia (
    id         BIGSERIAL    PRIMARY KEY,
    canal      VARCHAR(10)  NOT NULL CHECK (canal IN ('EMAIL', 'SMS', 'WHATSAPP')),
    created_at TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);
