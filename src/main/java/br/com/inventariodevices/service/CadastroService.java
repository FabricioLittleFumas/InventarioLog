package br.com.inventariodevices.service;

import br.com.inventariodevices.dto.PaginaResposta;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Transactional(readOnly = true)
public abstract class CadastroService<E, D> {

    @PersistenceContext
    private EntityManager em;
    private final JpaRepository<E, Long> repository;
    private final JpaSpecificationExecutor<E> consultas;
    private final String vinculo;
    private final boolean ordenarPorSoftware;

    protected <R extends JpaRepository<E, Long> & JpaSpecificationExecutor<E>>
            CadastroService(R repository, String vinculo) {
        this(repository, vinculo, false);
    }

    protected <R extends JpaRepository<E, Long> & JpaSpecificationExecutor<E>>
            CadastroService(R repository, String vinculo, boolean ordenarPorSoftware) {
        this.repository = repository;
        this.consultas = repository;
        this.vinculo = vinculo;
        this.ordenarPorSoftware = ordenarPorSoftware;
    }

    protected abstract E novo();
    protected abstract void preencher(E item, D dados);
    protected abstract D resposta(E item);

    protected ResponseStatusException invalido(String detalhe) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, detalhe);
    }

    protected <T> T referencia(Class<T> tipo, Long id) {
        if (id == null) return null;
        T entidade = em.find(tipo, id);
        if (entidade == null) throw invalido(tipo.getSimpleName() + " inexistente");
        return entidade;
    }

    private E buscar(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public D obter(Long id) {
        return resposta(buscar(id));
    }

    public PaginaResposta<D> listar(int page, int size, Long computadorId, Long inventarioId, String busca) {
        if (page < 0 || size < 1 || size > 100 || (long) page * size > Integer.MAX_VALUE) {
            throw invalido("Pagina ou tamanho invalido");
        }
        if ((computadorId != null && !"computador".equals(vinculo))
                || (inventarioId != null && !"inventario".equals(vinculo))) {
            throw invalido("Filtro incompativel");
        }
        Long id = computadorId != null ? computadorId : inventarioId;
        Specification<E> filtro = (root, query, cb) -> id == null ? cb.conjunction()
                : cb.equal(root.get(vinculo).get("id"), id);
        if (!busca.isBlank()) filtro = filtro.and(PesquisaInventario.contem(busca.strip()));
        var ordenacao = ordenarPorSoftware
                ? Sort.by(Sort.Order.asc("software.nome").ignoreCase(), Sort.Order.asc("id"))
                : Sort.by("id").descending();
        var pagina = consultas.findAll(filtro,
                PageRequest.of(page, size, ordenacao)).map(this::resposta);
        return new PaginaResposta<>(pagina.getContent(), page, size, pagina.getTotalElements(),
                pagina.getTotalPages(), pagina.isFirst(), pagina.isLast());
    }

    @Transactional
    public D criar(D dados) {
        E item = novo();
        preencher(item, dados);
        return resposta(repository.saveAndFlush(item));
    }

    @Transactional
    public D atualizar(Long id, D dados) {
        E item = buscar(id);
        preencher(item, dados);
        repository.flush();
        return resposta(item);
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(buscar(id));
        repository.flush();
    }
}
