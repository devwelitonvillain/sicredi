package com.sicredi.channel.adapter.out.persistence.mapper;

import com.sicredi.channel.adapter.out.persistence.entity.PreferenciaEmailEntity;
import com.sicredi.channel.adapter.out.persistence.entity.PreferenciaEntity;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.PreferenciaEmail;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PreferenciaMapper {

    public Preferencia toDomain(PreferenciaEntity entity) {
        List<PreferenciaEmail> emails = entity.getEmails().stream()
                .map(this::toEmailDomain)
                .toList();

        return new Preferencia(
                entity.getId(),
                entity.getCanal(),
                emails,
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public PreferenciaEntity toEntity(Preferencia domain) {
        PreferenciaEntity entity = PreferenciaEntity.builder()
                .id(domain.getId())
                .canal(domain.getCanal())
                .createdAt(domain.getCreatedAt())
                .updatedAt(domain.getUpdatedAt())
                .emails(new ArrayList<>())
                .build();

        List<PreferenciaEmailEntity> emailEntities = domain.getEmails().stream()
                .map(emailDomain -> toEmailEntity(emailDomain, entity))
                .toList();

        entity.getEmails().addAll(emailEntities);
        return entity;
    }

    public void updateEntity(PreferenciaEntity entity, Preferencia domain) {
        entity.setCanal(domain.getCanal());
        entity.setUpdatedAt(domain.getUpdatedAt());

        entity.getEmails().clear();

        List<PreferenciaEmailEntity> newEmails = domain.getEmails().stream()
                .map(emailDomain -> toEmailEntity(emailDomain, entity))
                .toList();

        entity.getEmails().addAll(newEmails);
    }

    private PreferenciaEmail toEmailDomain(PreferenciaEmailEntity entity) {
        return new PreferenciaEmail(
                entity.getId(),
                entity.getEmail(),
                entity.getTipo(),
                entity.isVerificado(),
                entity.getDataAtualizacao()
        );
    }

    private PreferenciaEmailEntity toEmailEntity(PreferenciaEmail domain, PreferenciaEntity parent) {
        return PreferenciaEmailEntity.builder()
                .id(domain.getId())
                .preferencia(parent)
                .email(domain.getEmail())
                .tipo(domain.getTipo())
                .verificado(domain.isVerificado())
                .dataAtualizacao(domain.getDataAtualizacao())
                .build();
    }
}
