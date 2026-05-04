CREATE TABLE preferencia_evento (
    id             BIGSERIAL    PRIMARY KEY,
    preferencia_id BIGINT       NOT NULL,
    tipo_evento    VARCHAR(20)  NOT NULL CHECK (tipo_evento IN ('CRIADO', 'ATUALIZADO', 'REMOVIDO')),
    payload        JSONB        NOT NULL,
    status         VARCHAR(15)  NOT NULL DEFAULT 'PENDENTE' CHECK (status IN ('PENDENTE', 'PROCESSADO', 'ERRO')),
    created_at     TIMESTAMPTZ  NOT NULL DEFAULT NOW(),
    processed_at   TIMESTAMPTZ
);

CREATE INDEX idx_preferencia_evento_status_created ON preferencia_evento(status, created_at);
