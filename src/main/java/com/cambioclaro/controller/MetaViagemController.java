package com.cambioclaro.controller;

import com.cambioclaro.model.MetaViagem;
import com.cambioclaro.service.MetaViagemService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/metas")
public class MetaViagemController extends BaseController<MetaViagem> {

    private final MetaViagemService metaService;

    public MetaViagemController(MetaViagemService service) {
        super(service, "/api/metas");
        this.metaService = service;
    }

    /** Metas de viagem de um usuário. */
    @GetMapping("/usuario/{usuarioId}")
    public List<MetaViagem> porUsuario(@PathVariable Long usuarioId) {
        return metaService.listarPorUsuario(usuarioId);
    }
}
