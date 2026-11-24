package com.cambioclaro.controller;

import com.cambioclaro.model.ArtigoEducativo;
import com.cambioclaro.service.ArtigoEducativoService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/artigos")
public class ArtigoEducativoController extends BaseController<ArtigoEducativo> {

    private final ArtigoEducativoService artigoService;

    public ArtigoEducativoController(ArtigoEducativoService service) {
        super(service, "/api/artigos");
        this.artigoService = service;
    }

    /** Artigos de uma categoria (ex.: Câmbio, Cartão internacional). */
    @GetMapping("/categoria/{categoria}")
    public List<ArtigoEducativo> porCategoria(@PathVariable String categoria) {
        return artigoService.listarPorCategoria(categoria);
    }
}
