package com.sicredi.channel.application.service;

import com.sicredi.channel.adapter.in.web.dto.response.PreferenciaResponse;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.PreferenciaAlteradaEvent;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.out.PreferenciaEventPublisherPort;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.time.OffsetDateTime;

@Service
public class PreferenciaEventService {

    private final PreferenciaEventPublisherPort eventPublisherPort;
    private final ObjectMapper objectMapper;

    public PreferenciaEventService(PreferenciaEventPublisherPort eventPublisherPort,
                                   ObjectMapper objectMapper) {
        this.eventPublisherPort = eventPublisherPort;
        this.objectMapper = objectMapper;
    }

    public void publish(Preferencia preferencia, TipoEvento tipoEvento) {
        String payload = serializePayload(preferencia);

        eventPublisherPort.publish(new PreferenciaAlteradaEvent(
                preferencia.getId(),
                tipoEvento,
                payload,
                OffsetDateTime.now()
        ));
    }

    private String serializePayload(Preferencia preferencia) {
        return objectMapper.writeValueAsString(PreferenciaResponse.from(preferencia));
    }
}
