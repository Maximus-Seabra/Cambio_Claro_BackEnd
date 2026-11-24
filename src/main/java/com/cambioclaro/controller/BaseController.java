package com.cambioclaro.controller;

import com.cambioclaro.model.BaseEntity;
import com.cambioclaro.service.BaseService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

/** Rotas CRUD padrão: GET (lista), GET /{id}, POST, PUT /{id}, DELETE /{id}. */
public abstract class BaseController<T extends BaseEntity> {

    private final BaseService<T> service;
    private final String basePath;

    protected BaseController(BaseService<T> service, String basePath) {
        this.service = service;
        this.basePath = basePath;
    }

    @GetMapping
    public List<T> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public T buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<T> criar(@Valid @RequestBody T entidade) {
        T criado = service.criar(entidade);
        return ResponseEntity.created(URI.create(basePath + "/" + criado.getId())).body(criado);
    }

    @PutMapping("/{id}")
    public T atualizar(@PathVariable Long id, @Valid @RequestBody T entidade) {
        return service.atualizar(id, entidade);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
