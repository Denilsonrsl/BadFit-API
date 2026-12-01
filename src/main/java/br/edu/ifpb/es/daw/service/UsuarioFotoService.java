package br.edu.ifpb.es.daw.service;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import br.edu.ifpb.es.daw.exception.ResourceNotFoundException;

@Service
public class UsuarioFotoService {

    private final JdbcTemplate jdbc;
    private final StorageService storageService;

    public UsuarioFotoService(JdbcTemplate jdbc, StorageService storageService) {
        this.jdbc = jdbc;
        this.storageService = storageService;
    }

    /** Retorna a key atual (pode ser null) ou lança 404 se o usuário não existe. */
    private String buscarKey(UUID id) {
        List<String> r = jdbc.query("select foto_key from tb_usuario where id = ?",
                (rs, i) -> rs.getString("foto_key"), id);
        if (r.isEmpty()) {
            throw new ResourceNotFoundException("Usuário não encontrado: " + id);
        }
        return r.get(0);
    }

    public String enviarFoto(UUID id, MultipartFile arquivo) throws IOException {
        String keyAntiga = buscarKey(id);

        String tipo = arquivo.getContentType();
        if (tipo == null || !tipo.startsWith("image/")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O arquivo deve ser uma imagem.");
        }

        String novaKey = storageService.upload(arquivo, "usuarios/" + id);
        jdbc.update("update tb_usuario set foto_key = ? where id = ?", novaKey, id);

        if (keyAntiga != null) {
            storageService.deletar(keyAntiga);
        }
        return novaKey;
    }

    public String urlFoto(UUID id) {
        String key = buscarKey(id);
        if (key == null) {
            throw new ResourceNotFoundException("O usuário não possui foto: " + id);
        }
        return storageService.gerarUrlAssinada(key, 10);
    }

    public void removerFoto(UUID id) {
        String key = buscarKey(id);
        if (key == null) {
            throw new ResourceNotFoundException("O usuário não possui foto: " + id);
        }
        storageService.deletar(key);
        jdbc.update("update tb_usuario set foto_key = null where id = ?", id);
    }
}
