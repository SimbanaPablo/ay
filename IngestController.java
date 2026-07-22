package com.programacion.rest;

import com.programacion.services.IngestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;

@RestController
@RequiredArgsConstructor
public class IngestController {

    final IngestService ingestService;

    @PostMapping(path = "/api/ingest", consumes = "multipart/form-data")
    public ResponseEntity<String> ingest(@RequestParam("file") MultipartFile file) throws Exception {
        if (file == null || file.isEmpty()) {
            return ResponseEntity.badRequest().body("Solo se permiten pdf's");
        }

        Path tempFile = Files.createTempFile("ingest-", ".pdf");

        file.transferTo(tempFile.toFile());
        try {

            int chunks = ingestService.ingest(tempFile.toFile());
            return ResponseEntity.ok().body("Ingerido OK: " + chunks + " chunks en la colleccion examen_rag");
        } finally {
            Files.deleteIfExists(tempFile);
        }
    }
}
