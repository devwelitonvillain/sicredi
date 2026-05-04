package com.sicredi.channel.domain.port.in;

import com.sicredi.channel.domain.model.Preferencia;

public interface CreatePreferenciaUseCase {
    Preferencia execute(Preferencia preferencia);
}
