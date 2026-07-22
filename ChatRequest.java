package com.programacion.rest;

public record ChatRequest(String message) {
    public ChatRequest {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje no " +
                    "puede estar vacio :C");
        }
    }
}
