package com.sicredi.channel.adapter.in.web.dto.response;

import com.sicredi.channel.domain.model.PreferenciaEmail;
import com.sicredi.channel.domain.model.TipoEmail;

import java.time.OffsetDateTime;

public record EmailResponse(
        Long id,
        String email,
        TipoEmail tipo,
        boolean verificado,
        OffsetDateTime dataAtualizacao
) {
    public static EmailResponse from(PreferenciaEmail domain) {
        return new EmailResponse(
                domain.getId(),
                domain.getEmail(),
                domain.getTipo(),
                domain.isVerificado(),
                domain.getDataAtualizacao()
        );
    }
}
