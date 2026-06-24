package com.dottutor.backend.common.exception;

/** Thrown for invalid client input that validation annotations don't cover. Mapped to HTTP 400. */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
