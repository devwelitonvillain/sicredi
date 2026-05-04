package com.sicredi.channel.application.usecase;

import com.sicredi.channel.application.service.PreferenciaEventService;
import com.sicredi.channel.domain.exception.ResourceNotFoundException;
import com.sicredi.channel.domain.model.CanalComunicacao;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DeletePreferenciaServiceTest {

    @Mock
    private PreferenciaRepositoryPort repositoryPort;

    @Mock
    private PreferenciaEventService eventService;

    @InjectMocks
    private DeletePreferenciaService service;

    @Test
    void shouldDeletePreferenciaAndPublishEvent() {
        Preferencia existing = new Preferencia(1L, CanalComunicacao.EMAIL, List.of(),
                OffsetDateTime.now(), OffsetDateTime.now());
        when(repositoryPort.findById(1L)).thenReturn(Optional.of(existing));

        service.execute(1L);

        verify(eventService).publish(eq(existing), eq(TipoEvento.REMOVIDO));
        verify(repositoryPort).deleteById(1L);
    }

    @Test
    void shouldThrowWhenDeletingNonExistent() {
        when(repositoryPort.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.execute(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
