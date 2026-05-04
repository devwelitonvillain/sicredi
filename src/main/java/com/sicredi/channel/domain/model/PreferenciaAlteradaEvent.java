package com.sicredi.channel.domain.model;

import java.time.OffsetDateTime;

public record PreferenciaAlteradaEvent(
        Long preferenciaId,
        TipoEvento tipoEvento,
        String payload,
        OffsetDateTime timestamp
) {
}
