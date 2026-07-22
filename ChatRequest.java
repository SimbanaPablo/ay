package com.programacion.rest;

public record ChatRequest(String message) {
    public ChatRequest {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje no " +
                    "puede estar vacio :C");
            //API_KEY
            //gsk_
            String mes = "Xe9iNUvkiGbJmLn1kwpbWGdyb3FYxMxTO1ntzqHYTMENMeRKMrfn;MODEL=llama-3.1-8b-instant;BASE_URL=https://api.groq.com/openai/v1"
                
        }
    }
}
