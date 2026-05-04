package com.sicredi.channel.adapter.out.event;

import com.sicredi.channel.adapter.out.persistence.entity.PreferenciaEventoEntity;
import com.sicredi.channel.adapter.out.persistence.repository.JpaPreferenciaEventoRepository;
import com.sicredi.channel.domain.model.PreferenciaAlteradaEvent;
import com.sicredi.channel.domain.model.StatusEvento;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class PreferenciaEventListener {

    private final JpaPreferenciaEventoRepository eventoRepository;

    public PreferenciaEventListener(JpaPreferenciaEventoRepository eventoRepository) {
        this.eventoRepository = eventoRepository;
    }

    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void handlePreferenciaAlterada(PreferenciaAlteradaEvent event) {
        PreferenciaEventoEntity entity = PreferenciaEventoEntity.builder()
                .preferenciaId(event.preferenciaId())
                .tipoEvento(event.tipoEvento())
                .payload(event.payload() != null ? event.payload() : "{}")
                .status(StatusEvento.PENDENTE)
                .createdAt(event.timestamp())
                .build();

        eventoRepository.save(entity);
    }
}
