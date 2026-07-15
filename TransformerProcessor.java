package com.programacion.examen.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransformerProcessor {
    public List<Document> procesar(List<Document> documents) {
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                .withChunkSize(800)
                .build();
        List<Document> splitted = splitter.split(documents);
        return TokenTextSplitter.builder().withChunkSize(800).build().split(documents);
    }
}
