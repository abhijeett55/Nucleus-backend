package com.nucleus.authenticationservice.exception;

import java.time.*;
import java.util.*;



public record ErrorResponse(
    String message,
    Instant timestamp,
    List<FieldError> fieldErrors) {

    public ErrorResponse(String message) {
        this(message, Instant.now(), null);
    }

    public ErrorResponse(String message, List<FieldError> fieldErrors) {
        this(message, Instant.now(), fieldErrors);
    }
    public record FieldError(String field, String message) { }


}