package com.cambioclaro.service;

import com.cambioclaro.model.ArtigoEducativo;
import com.cambioclaro.repository.ArtigoEducativoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ArtigoEducativoService extends BaseService<ArtigoEducativo> {

    private final ArtigoEducativoRepository artigoRepository;

    public ArtigoEducativoService(ArtigoEducativoRepository repository) {
        super(repository, "Artigo");
        this.artigoRepository = repository;
    }

    @Transactional(readOnly = true)
    public List<ArtigoEducativo> listarPorCategoria(String categoria) {
        return artigoRepository.findByCategoriaIgnoreCase(categoria);
    }
}
