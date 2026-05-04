package com.sicredi.channel.adapter.in.web.dto.response;

import com.sicredi.channel.domain.model.CanalComunicacao;
import com.sicredi.channel.domain.model.Preferencia;

import java.util.List;

public record PreferenciaResponse(
        Long id,
        CanalComunicacao preferenciaCanalComunicacao,
        List<EmailResponse> emails
) {
    public static PreferenciaResponse from(Preferencia domain) {
        List<EmailResponse> emailResponses = domain.getEmails().stream()
                .map(EmailResponse::from)
                .toList();

        return new PreferenciaResponse(
                domain.getId(),
                domain.getCanal(),
                emailResponses
        );
    }
}
