package com.sicredi.channel.domain.port.in;

import com.sicredi.channel.domain.model.Preferencia;

public interface UpdatePreferenciaUseCase {
    Preferencia execute(Long id, Preferencia preferencia);
}
