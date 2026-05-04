package com.sicredi.channel.domain.exception;

public class ResourceNotFoundException extends RuntimeException {

    private final Long resourceId;

    public ResourceNotFoundException(Long resourceId) {
        super("Recurso não encontrado com id: " + resourceId);
        this.resourceId = resourceId;
    }

    public Long getResourceId() {
        return resourceId;
    }
}
