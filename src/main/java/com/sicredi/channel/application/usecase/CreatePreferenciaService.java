package com.sicredi.channel.application.usecase;

import com.sicredi.channel.application.service.PreferenciaEventService;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.in.CreatePreferenciaUseCase;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class CreatePreferenciaService implements CreatePreferenciaUseCase {

    private final PreferenciaRepositoryPort repositoryPort;
    private final PreferenciaEventService eventService;

    public CreatePreferenciaService(PreferenciaRepositoryPort repositoryPort,
                                    PreferenciaEventService eventService) {
        this.repositoryPort = repositoryPort;
        this.eventService = eventService;
    }

    @Override
    @Transactional
    public Preferencia execute(Preferencia preferencia) {
        OffsetDateTime now = OffsetDateTime.now();
        preferencia.setCreatedAt(now);
        preferencia.setUpdatedAt(now);

        preferencia.getEmails().forEach(email -> email.setDataAtualizacao(now));

        Preferencia saved = repositoryPort.save(preferencia);

        eventService.publish(saved, TipoEvento.CRIADO);

        return saved;
    }
}
