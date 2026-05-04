package com.sicredi.channel.domain.model;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

public class Preferencia {

    private Long id;
    private CanalComunicacao canal;
    private List<PreferenciaEmail> emails;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public Preferencia() {
        this.emails = new ArrayList<>();
    }

    public Preferencia(Long id, CanalComunicacao canal, List<PreferenciaEmail> emails,
                       OffsetDateTime createdAt, OffsetDateTime updatedAt) {
        this.id = id;
        this.canal = canal;
        this.emails = emails != null ? emails : new ArrayList<>();
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CanalComunicacao getCanal() {
        return canal;
    }

    public void setCanal(CanalComunicacao canal) {
        this.canal = canal;
    }

    public List<PreferenciaEmail> getEmails() {
        return emails;
    }

    public void setEmails(List<PreferenciaEmail> emails) {
        this.emails = emails != null ? emails : new ArrayList<>();
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
