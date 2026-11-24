package com.cambioclaro.controller;

import com.cambioclaro.model.Cotacao;
import com.cambioclaro.service.CotacaoService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cotacoes")
public class CotacaoController extends BaseController<Cotacao> {

    private final CotacaoService cotacaoService;

    public CotacaoController(CotacaoService service) {
        super(service, "/api/cotacoes");
        this.cotacaoService = service;
    }

    /** Histórico de cotações de uma moeda (mais recentes primeiro). */
    @GetMapping("/moeda/{moedaId}")
    public List<Cotacao> porMoeda(@PathVariable Long moedaId) {
        return cotacaoService.listarPorMoeda(moedaId);
    }

    /** Cotação mais recente de uma moeda. */
    @GetMapping("/moeda/{moedaId}/ultima")
    public Cotacao ultima(@PathVariable Long moedaId) {
        return cotacaoService.ultimaDaMoeda(moedaId);
    }
}
