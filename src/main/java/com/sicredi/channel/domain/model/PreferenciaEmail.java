package com.sicredi.channel.domain.model;

import java.time.OffsetDateTime;

public class PreferenciaEmail {

    private Long id;
    private String email;
    private TipoEmail tipo;
    private boolean verificado;
    private OffsetDateTime dataAtualizacao;

    public PreferenciaEmail() {
    }

    public PreferenciaEmail(Long id, String email, TipoEmail tipo, boolean verificado,
                            OffsetDateTime dataAtualizacao) {
        this.id = id;
        this.email = email;
        this.tipo = tipo;
        this.verificado = verificado;
        this.dataAtualizacao = dataAtualizacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TipoEmail getTipo() {
        return tipo;
    }

    public void setTipo(TipoEmail tipo) {
        this.tipo = tipo;
    }

    public boolean isVerificado() {
        return verificado;
    }

    public void setVerificado(boolean verificado) {
        this.verificado = verificado;
    }

    public OffsetDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(OffsetDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
}
