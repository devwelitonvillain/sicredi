package com.sicredi.channel.adapter.out.event;

import com.sicredi.channel.domain.model.PreferenciaAlteradaEvent;
import com.sicredi.channel.domain.port.out.PreferenciaEventPublisherPort;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class SpringPreferenciaEventPublisher implements PreferenciaEventPublisherPort {

    private final ApplicationEventPublisher applicationEventPublisher;

    public SpringPreferenciaEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void publish(PreferenciaAlteradaEvent event) {
        applicationEventPublisher.publishEvent(event);
    }
}
