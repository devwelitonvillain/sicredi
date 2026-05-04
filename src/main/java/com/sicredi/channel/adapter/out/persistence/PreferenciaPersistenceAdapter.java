package com.sicredi.channel.adapter.out.persistence;

import com.sicredi.channel.adapter.out.persistence.entity.PreferenciaEntity;
import com.sicredi.channel.adapter.out.persistence.mapper.PreferenciaMapper;
import com.sicredi.channel.adapter.out.persistence.repository.JpaPreferenciaRepository;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PreferenciaPersistenceAdapter implements PreferenciaRepositoryPort {

    private final JpaPreferenciaRepository jpaRepository;
    private final PreferenciaMapper mapper;

    public PreferenciaPersistenceAdapter(JpaPreferenciaRepository jpaRepository,
                                         PreferenciaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Preferencia save(Preferencia preferencia) {
        PreferenciaEntity entity;

        if (preferencia.getId() != null) {
            entity = jpaRepository.findById(preferencia.getId()).orElse(null);
            if (entity != null) {
                mapper.updateEntity(entity, preferencia);
            } else {
                entity = mapper.toEntity(preferencia);
            }
        } else {
            entity = mapper.toEntity(preferencia);
        }

        PreferenciaEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Preferencia> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Preferencia> findAll() {
        return jpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}
