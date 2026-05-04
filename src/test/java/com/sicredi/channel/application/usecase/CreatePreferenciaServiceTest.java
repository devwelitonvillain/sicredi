package com.sicredi.channel.application.usecase;

import com.sicredi.channel.application.service.PreferenciaEventService;
import com.sicredi.channel.domain.model.CanalComunicacao;
import com.sicredi.channel.domain.model.Preferencia;
import com.sicredi.channel.domain.model.PreferenciaEmail;
import com.sicredi.channel.domain.model.TipoEmail;
import com.sicredi.channel.domain.model.TipoEvento;
import com.sicredi.channel.domain.port.out.PreferenciaRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreatePreferenciaServiceTest {

    @Mock
    private PreferenciaRepositoryPort repositoryPort;

    @Mock
    private PreferenciaEventService eventService;

    @InjectMocks
    private CreatePreferenciaService service;

    private Preferencia input;

    @BeforeEach
    void setUp() {
        PreferenciaEmail email = new PreferenciaEmail(null, "test@example.com", TipoEmail.PESSOAL, false, null);
        input = new Preferencia(null, CanalComunicacao.EMAIL, List.of(email), null, null);
    }

    @Test
    void shouldCreatePreferenciaAndPublishEvent() {
        Preferencia saved = new Preferencia(1L, CanalComunicacao.EMAIL, input.getEmails(), null, null);
        when(repositoryPort.save(any(Preferencia.class))).thenReturn(saved);

        Preferencia result = service.execute(input);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getCanal()).isEqualTo(CanalComunicacao.EMAIL);
        verify(repositoryPort).save(any(Preferencia.class));
        verify(eventService).publish(eq(saved), eq(TipoEvento.CRIADO));
    }

    @Test
    void shouldSetTimestampsOnCreation() {
        when(repositoryPort.save(any(Preferencia.class))).thenAnswer(inv -> inv.getArgument(0));

        service.execute(input);

        ArgumentCaptor<Preferencia> captor = ArgumentCaptor.forClass(Preferencia.class);
        verify(repositoryPort).save(captor.capture());
        assertThat(captor.getValue().getCreatedAt()).isNotNull();
        assertThat(captor.getValue().getUpdatedAt()).isNotNull();
        assertThat(captor.getValue().getEmails().getFirst().getDataAtualizacao()).isNotNull();
    }
}
