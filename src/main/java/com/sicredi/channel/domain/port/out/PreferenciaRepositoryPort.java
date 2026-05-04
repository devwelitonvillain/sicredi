package com.sicredi.channel.domain.port.out;

import com.sicredi.channel.domain.model.Preferencia;

import java.util.List;
import java.util.Optional;

public interface PreferenciaRepositoryPort {

    Preferencia save(Preferencia preferencia);

    Optional<Preferencia> findById(Long id);

    List<Preferencia> findAll();

    void deleteById(Long id);

    boolean existsById(Long id);
}
