package com.sicredi.channel.application.usecase;

import com.sicredi.channel.application.service.PreferenciaEventService;
import com.sicredi.channel.domain.exception.ResourceNotFoundException;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.in.DeletePreferenciaUseCase;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeletePreferenciaService implements DeletePreferenciaUseCase {

    private final PreferenciaRepositoryPort repositoryPort;
    private final PreferenciaEventService eventService;

    public DeletePreferenciaService(PreferenciaRepositoryPort repositoryPort,
                                    PreferenciaEventService eventService) {
        this.repositoryPort = repositoryPort;
        this.eventService = eventService;
    }

    @Override
    @Transactional
    public void execute(Long id) {
        Preferencia existing = repositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));

        eventService.publish(existing, TipoEvento.REMOVIDO);

        repositoryPort.deleteById(id);
    }
}
