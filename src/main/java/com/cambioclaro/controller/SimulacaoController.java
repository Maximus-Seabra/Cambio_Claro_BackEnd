package com.cambioclaro.controller;

import com.cambioclaro.model.Simulacao;
import com.cambioclaro.service.SimulacaoService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/simulacoes")
public class SimulacaoController extends BaseController<Simulacao> {

    private final SimulacaoService simulacaoService;

    public SimulacaoController(SimulacaoService service) {
        super(service, "/api/simulacoes");
        this.simulacaoService = service;
    }

    /** Histórico de simulações de um usuário. */
    @GetMapping("/usuario/{usuarioId}")
    public List<Simulacao> porUsuario(@PathVariable Long usuarioId) {
        return simulacaoService.listarPorUsuario(usuarioId);
    }
}
