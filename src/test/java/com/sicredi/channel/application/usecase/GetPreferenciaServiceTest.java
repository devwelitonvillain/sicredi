package com.sicredi.channel.application.usecase;

import com.sicredi.channel.domain.exception.ResourceNotFoundException;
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
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetPreferenciaServiceTest {

    @Mock
    private PreferenciaRepositoryPort repositoryPort;

    @InjectMocks
    private GetPreferenciaService service;

    @Test
    void shouldReturnPreferenciaWhenFound() {
        Preferencia preferencia = new Preferencia(1L, CanalComunicacao.SMS, List.of(),
                OffsetDateTime.now(), OffsetDateTime.now());
        when(repositoryPort.findById(1L)).thenReturn(Optional.of(preferencia));

        Preferencia result = service.execute(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getCanal()).isEqualTo(CanalComunicacao.SMS);
    }

    @Test
    void shouldThrowWhenNotFound() {
        when(repositoryPort.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.execute(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
