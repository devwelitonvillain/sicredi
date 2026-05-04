package com.sicredi.channel.domain.port.in;

import com.sicredi.channel.domain.model.Preferencia;

import java.util.List;

public interface ListPreferenciaUseCase {
    List<Preferencia> execute();
}
