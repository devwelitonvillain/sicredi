package com.sicredi.channel.application.usecase;

import com.sicredi.channel.domain.model.CanalComunicacao;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.OffsetDateTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ListPreferenciaServiceTest {

    @Mock
    private PreferenciaRepositoryPort repositoryPort;

    @InjectMocks
    private ListPreferenciaService service;

    @Test
    void shouldReturnAllPreferencias() {
        List<Preferencia> preferencias = List.of(
                new Preferencia(1L, CanalComunicacao.EMAIL, List.of(), OffsetDateTime.now(), OffsetDateTime.now()),
                new Preferencia(2L, CanalComunicacao.SMS, List.of(), OffsetDateTime.now(), OffsetDateTime.now())
        );
        when(repositoryPort.findAll()).thenReturn(preferencias);

        List<Preferencia> result = service.execute();

        assertThat(result).hasSize(2);
    }

    @Test
    void shouldReturnEmptyListWhenNone() {
        when(repositoryPort.findAll()).thenReturn(List.of());

        List<Preferencia> result = service.execute();

        assertThat(result).isEmpty();
    }
}
