package com.sicredi.channel.application.usecase;

import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.port.in.ListPreferenciaUseCase;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ListPreferenciaService implements ListPreferenciaUseCase {

    private final PreferenciaRepositoryPort repositoryPort;

    public ListPreferenciaService(PreferenciaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Preferencia> execute() {
        return repositoryPort.findAll();
    }
}
