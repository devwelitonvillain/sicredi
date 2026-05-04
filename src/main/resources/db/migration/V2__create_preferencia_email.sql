CREATE TABLE preferencia_email (
    id              BIGSERIAL    PRIMARY KEY,
    preferencia_id  BIGINT       NOT NULL REFERENCES preferencia(id) ON DELETE CASCADE,
    email           VARCHAR(255) NOT NULL,
    tipo            VARCHAR(10)  NOT NULL CHECK (tipo IN ('PESSOAL', 'COMERCIAL')),
    verificado      BOOLEAN      NOT NULL DEFAULT FALSE,
    data_atualizacao TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_preferencia_email_preferencia_id ON preferencia_email(preferencia_id);
