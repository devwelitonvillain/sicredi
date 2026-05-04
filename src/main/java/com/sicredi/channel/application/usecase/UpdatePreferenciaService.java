package com.sicredi.channel.application.usecase;

import com.sicredi.channel.application.service.PreferenciaEventService;
import com.sicredi.channel.domain.exception.ResourceNotFoundException;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.in.UpdatePreferenciaUseCase;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class UpdatePreferenciaService implements UpdatePreferenciaUseCase {

    private final PreferenciaRepositoryPort repositoryPort;
    private final PreferenciaEventService eventService;

    public UpdatePreferenciaService(PreferenciaRepositoryPort repositoryPort,
                                    PreferenciaEventService eventService) {
        this.repositoryPort = repositoryPort;
        this.eventService = eventService;
    }

    @Override
    @Transactional
    public Preferencia execute(Long id, Preferencia preferencia) {
        Preferencia existing = repositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        OffsetDateTime now = OffsetDateTime.now();

        existing.setCanal(preferencia.getCanal());
        existing.setUpdatedAt(now);
        existing.setEmails(preferencia.getEmails());
        existing.getEmails().forEach(email -> email.setDataAtualizacao(now));

        Preferencia updated = repositoryPort.save(existing);

        eventService.publish(updated, TipoEvento.ATUALIZADO);

        return updated;
    }
}
