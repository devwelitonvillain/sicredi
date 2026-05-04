package com.sicredi.channel.domain.port.out;

import com.sicredi.channel.domain.model.PreferenciaAlteradaEvent;

public interface PreferenciaEventPublisherPort {
    void publish(PreferenciaAlteradaEvent event);
}
