package br.edu.ifpb.es.daw.service;

import br.edu.ifpb.es.daw.entity.Plano;
import br.edu.ifpb.es.daw.exception.ServicoIndisponivelException;
import br.edu.ifpb.es.daw.repository.PlanoRepository;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Leitura de plano priorizando disponibilidade e baixa latencia (AP / EL).
 *
 * - cacheFresco: copia recente (TTL curto). Se existe, responde sem ir ao banco.
 * - cacheAntigo: ultima copia conhecida, sem expiracao por tempo. So e usada
 *   quando o banco nao responde (falha ou demora mais que o limite).
 *
 * O preco: em caso de falha o cliente pode receber um dado levemente
 * desatualizado (consistencia eventual), mas a API continua respondendo.
 */
@Service
public class PlanoService {

    private static final Logger log = LoggerFactory.getLogger(PlanoService.class);

    // Se o banco nao responder neste tempo, usa a ultima copia conhecida
    private static final long LIMITE_BANCO_MS = 2000;

    private final PlanoRepository repository;
    private final Cache<Long, Plano> cacheFresco;
    private final Cache<Long, Plano> cacheAntigo;

    public PlanoService(PlanoRepository repository,
                        @Value("${planos.cache.ttl-segundos:300}") long ttlSegundos) {
        this.repository = repository;
        this.cacheFresco = Caffeine.newBuilder()
                .expireAfterWrite(Duration.ofSeconds(ttlSegundos))
                .maximumSize(500)
                .build();
        this.cacheAntigo = Caffeine.newBuilder()
                .maximumSize(1000)
                .build();
    }

    public Page<Plano> listar(String nome, Pageable pageable) {
        if (nome != null && !nome.isBlank()) {
            return repository.findByNomeContainingIgnoreCase(nome, pageable);
        }

        return repository.findAll(pageable);
    }

    public Plano salvar(Plano plano) {
        Plano salvo = repository.save(plano);
        guardarNosCaches(salvo);
        return salvo;
    }

    public Plano buscarPorId(Long id) {
        // 1. Copia recente: responde na hora, sem tocar no banco
        Plano recente = cacheFresco.getIfPresent(id);
        if (recente != null) {
            log.info("CACHE HIT plano id={}", id);
            return recente;
        }

        // 2. Sem copia recente: tenta o banco, com tempo limite
        try {
            Plano plano = consultarBanco(id);
            log.info("CACHE MISS plano id={} (consultou o banco)", id);

            if (plano != null) {
                guardarNosCaches(plano);
            }

            return plano;
        } catch (ServicoIndisponivelException ex) {
            // 3. Banco indisponivel: prefere responder com dado antigo a dar erro (AP)
            Plano antigo = cacheAntigo.getIfPresent(id);
            if (antigo != null) {
                log.warn("BANCO INDISPONIVEL plano id={}: devolvendo ultima copia conhecida (STALE)", id);
                return antigo;
            }

            log.error("BANCO INDISPONIVEL plano id={} e nao ha copia guardada", id);
            throw ex;
        }
    }

    public Plano atualizar(Long id, Plano planoAtualizado) {
        // Busca direto no banco, para nao alterar o objeto que esta guardado no cache
        Plano plano = repository.findById(id).orElse(null);

        if (plano == null) {
            return null;
        }

        plano.setNome(planoAtualizado.getNome());
        plano.setValor(planoAtualizado.getValor());
        plano.setDuracao(planoAtualizado.getDuracao());

        Plano salvo = repository.save(plano);

        // Read-your-writes: quem acabou de alterar ja le o valor novo
        guardarNosCaches(salvo);
        log.info("CACHE UPDATE plano id={} (atualizar)", id);

        return salvo;
    }

    public void excluir(Long id) {
        repository.deleteById(id);

        cacheFresco.invalidate(id);
        cacheAntigo.invalidate(id);
        log.info("CACHE INVALIDATE plano id={} (excluir)", id);
    }

    private void guardarNosCaches(Plano plano) {
        cacheFresco.put(plano.getId(), plano);
        cacheAntigo.put(plano.getId(), plano);
    }

    private Plano consultarBanco(Long id) {
        try {
            return CompletableFuture
                    .supplyAsync(() -> repository.findById(id).orElse(null))
                    .get(LIMITE_BANCO_MS, TimeUnit.MILLISECONDS);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new ServicoIndisponivelException("A consulta ao banco foi interrompida.", ex);
        } catch (ExecutionException | TimeoutException ex) {
            throw new ServicoIndisponivelException("O banco de dados não respondeu a tempo.", ex);
        }
    }
}
