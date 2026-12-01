package br.edu.ifpb.es.daw.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.edu.ifpb.es.daw.service.StorageService;

@RestController
@RequestMapping("/storage")
public class StorageController {

    private final StorageService storageService;

    public StorageController(StorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> upload(
            @RequestParam("arquivo") MultipartFile arquivo,
            @RequestParam(value = "pasta", defaultValue = "geral") String pasta) throws IOException {
        String key = storageService.upload(arquivo, pasta);
        return ResponseEntity.ok(Map.of("key", key));
    }

    @GetMapping("/url")
    public ResponseEntity<Map<String, String>> url(@RequestParam("key") String key) {
        return ResponseEntity.ok(Map.of("url", storageService.gerarUrlAssinada(key, 10)));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletar(@RequestParam("key") String key) {
        storageService.deletar(key);
        return ResponseEntity.noContent().build();
    }
}
