package com.sicredi.channel.adapter.out.persistence.entity;

import com.sicredi.channel.domain.model.TipoEmail;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Entity
@Table(name = "preferencia_email")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PreferenciaEmailEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "preferencia_id", nullable = false)
    private PreferenciaEntity preferencia;

    @Column(name = "email", nullable = false, length = 255)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 10)
    private TipoEmail tipo;

    @Column(name = "verificado", nullable = false)
    private boolean verificado;

    @Column(name = "data_atualizacao", nullable = false)
    private OffsetDateTime dataAtualizacao;
}
