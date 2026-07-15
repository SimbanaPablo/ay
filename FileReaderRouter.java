package com.programacion.examen.routers;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileReaderRouter extends RouteBuilder {

    @Value("${app.files.inbound:C:/home}")
    String inPath;
    @Override
    public void configure() throws Exception {
        String from = "file:%s?antInclude=*.pdf&delay=1000&move=procesados".formatted(inPath);
        from(from)
                .log("Archivo leído: ${header.CamelFileName}")
                .bean("fileProcessor", "procesar")
                .bean("transformerProcessor", "procesar")
                .bean("embeddingProcessor", "procesar");
    }
}
