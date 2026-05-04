package com.sicredi.channel.application.usecase;

import com.sicredi.channel.domain.exception.ResourceNotFoundException;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.port.in.GetPreferenciaUseCase;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetPreferenciaService implements GetPreferenciaUseCase {

    private final PreferenciaRepositoryPort repositoryPort;

    public GetPreferenciaService(PreferenciaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    @Transactional(readOnly = true)
    public Preferencia execute(Long id) {
        return repositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
    }
}
