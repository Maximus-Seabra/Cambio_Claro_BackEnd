package com.cambioclaro.service;

import com.cambioclaro.exception.RecursoNaoEncontradoException;
import com.cambioclaro.model.BaseEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

/** CRUD genérico. Os serviços concretos podem sobrescrever {@link #prepararParaSalvar}. */
@Transactional
public abstract class BaseService<T extends BaseEntity> {

    protected final JpaRepository<T, Long> repository;
    private final String nomeRecurso;

    protected BaseService(JpaRepository<T, Long> repository, String nomeRecurso) {
        this.repository = repository;
        this.nomeRecurso = nomeRecurso;
    }

    /** Hook para validar/completar a entidade antes de gravar. */
    protected void prepararParaSalvar(T entidade) {
    }

    @Transactional(readOnly = true)
    public List<T> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public T buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(nomeRecurso + " não encontrado(a): id " + id));
    }

    public T criar(T entidade) {
        entidade.setId(null);
        prepararParaSalvar(entidade);
        return repository.save(entidade);
    }

    public T atualizar(Long id, T entidade) {
        buscar(id);
        entidade.setId(id);
        prepararParaSalvar(entidade);
        return repository.save(entidade);
    }

    public void excluir(Long id) {
        T existente = buscar(id);
        repository.delete(existente);
        repository.flush();
    }
}
