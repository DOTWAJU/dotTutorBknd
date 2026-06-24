package com.dottutor.backend.common.exception;

/** Thrown when a requested entity cannot be found. Mapped to HTTP 404. */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String entity, String id) {
        super(entity + " not found with id: " + id);
    }
}
