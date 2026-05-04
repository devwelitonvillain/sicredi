package com.sicredi.channel.adapter.in.web.dto.request;

import com.sicredi.channel.domain.model.TipoEmail;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EmailRequest(
        @NotBlank(message = "email é obrigatório")
        @Email(message = "formato de email inválido")
        String email,

        @NotNull(message = "tipo é obrigatório")
        TipoEmail tipo,

        Boolean verificado
) {
}
