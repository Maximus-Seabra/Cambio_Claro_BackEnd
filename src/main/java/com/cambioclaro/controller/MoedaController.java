package com.cambioclaro.controller;

import com.cambioclaro.model.Moeda;
import com.cambioclaro.service.MoedaService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/moedas")
public class MoedaController extends BaseController<Moeda> {

    public MoedaController(MoedaService service) {
        super(service, "/api/moedas");
    }
}
