package com.cambioclaro.service;

import com.cambioclaro.model.Moeda;
import com.cambioclaro.repository.MoedaRepository;
import org.springframework.stereotype.Service;

@Service
public class MoedaService extends BaseService<Moeda> {

    public MoedaService(MoedaRepository repository) {
        super(repository, "Moeda");
    }

    @Override
    protected void prepararParaSalvar(Moeda moeda) {
        moeda.setCodigo(moeda.getCodigo().trim().toUpperCase());
    }
}
