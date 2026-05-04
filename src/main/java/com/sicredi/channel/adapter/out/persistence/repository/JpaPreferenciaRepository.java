package com.sicredi.channel.adapter.out.persistence.repository;

import com.sicredi.channel.adapter.out.persistence.entity.PreferenciaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaPreferenciaRepository extends JpaRepository<PreferenciaEntity, Long> {
}
