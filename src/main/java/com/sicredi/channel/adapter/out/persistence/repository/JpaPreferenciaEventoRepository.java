package com.sicredi.channel.adapter.out.persistence.repository;

import com.sicredi.channel.adapter.out.persistence.entity.PreferenciaEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPreferenciaEventoRepository extends JpaRepository<PreferenciaEventoEntity, Long> {
}
