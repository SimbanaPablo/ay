package com.programacion.examen.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;

@Component
public class FileProcessor {
    public List<Document> procesar (File file){
        return new TikaDocumentReader(new FileSystemResource(file)).get();
    }
}
