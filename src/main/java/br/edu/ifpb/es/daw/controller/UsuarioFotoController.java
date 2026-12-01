package br.edu.ifpb.es.daw.controller;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.edu.ifpb.es.daw.service.UsuarioFotoService;

@RestController
@RequestMapping("/api/usuarios/{id}/foto")
public class UsuarioFotoController {

    private final UsuarioFotoService service;

    public UsuarioFotoController(UsuarioFotoService service) {
        this.service = service;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Map<String, String>> enviar(
            @PathVariable UUID id,
            @RequestParam("arquivo") MultipartFile arquivo) throws IOException {
        return ResponseEntity.ok(Map.of("key", service.enviarFoto(id, arquivo)));
    }

    @GetMapping
    public ResponseEntity<Map<String, String>> url(@PathVariable UUID id) {
        return ResponseEntity.ok(Map.of("url", service.urlFoto(id)));
    }

    @DeleteMapping
    public ResponseEntity<Void> remover(@PathVariable UUID id) {
        service.removerFoto(id);
        return ResponseEntity.noContent().build();
    }
}
