package com.sicredi.channel.application.usecase;

import com.sicredi.channel.application.service.PreferenciaEventService;
import com.sicredi.channel.domain.exception.ResourceNotFoundException;
import com.sicredi.channel.domain.model.CanalComunicacao;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.PreferenciaEmail;
import com.sicredi.channel.domain.model.TipoEmail;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdatePreferenciaServiceTest {

    @Mock
    private PreferenciaRepositoryPort repositoryPort;

    @Mock
    private PreferenciaEventService eventService;

    @InjectMocks
    private UpdatePreferenciaService service;

    @Test
    void shouldUpdatePreferenciaAndPublishEvent() {
        Preferencia existing = new Preferencia(1L, CanalComunicacao.EMAIL, new ArrayList<>(),
                OffsetDateTime.now(), OffsetDateTime.now());
        when(repositoryPort.findById(1L)).thenReturn(Optional.of(existing));
        when(repositoryPort.save(any(Preferencia.class))).thenAnswer(inv -> inv.getArgument(0));

        PreferenciaEmail newEmail = new PreferenciaEmail(null, "new@test.com", TipoEmail.COMERCIAL, false, null);
        Preferencia update = new Preferencia(null, CanalComunicacao.WHATSAPP, List.of(newEmail), null, null);

        Preferencia result = service.execute(1L, update);

        assertThat(result.getCanal()).isEqualTo(CanalComunicacao.WHATSAPP);
        assertThat(result.getEmails()).hasSize(1);
        verify(eventService).publish(any(Preferencia.class), eq(TipoEvento.ATUALIZADO));
    }

    @Test
    void shouldThrowWhenUpdatingNonExistent() {
        when(repositoryPort.findById(99L)).thenReturn(Optional.empty());

        Preferencia update = new Preferencia(null, CanalComunicacao.SMS, List.of(), null, null);

        assertThatThrownBy(() -> service.execute(99L, update))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
