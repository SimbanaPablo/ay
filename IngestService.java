package com.programacion.services;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IngestService {

    final VectorStore vectorStore;

    public int ingest(File file){
        var resource = new FileSystemResource(file);
        System.out.printf("Esto tiene el resource: "+resource);
        var reader = new TikaDocumentReader(resource);
        System.out.printf("Esto tiene el reader: "+reader);
        List<Document> documents = reader.get();

        var splitter = TokenTextSplitter.builder()
                .withChunkSize(300)
                .build();

        List<Document> chuncks = splitter.split(documents);
        vectorStore.add(chuncks);

        return chuncks.size();
    }
}
