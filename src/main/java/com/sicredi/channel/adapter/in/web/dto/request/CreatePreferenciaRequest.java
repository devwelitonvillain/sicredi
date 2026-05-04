package com.sicredi.channel.adapter.in.web.dto.request;

import com.sicredi.channel.domain.model.CanalComunicacao;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreatePreferenciaRequest(
        @NotNull(message = "preferenciaCanalComunicacao é obrigatório")
        CanalComunicacao preferenciaCanalComunicacao,

        @Valid
        List<EmailRequest> emails
) {
}
