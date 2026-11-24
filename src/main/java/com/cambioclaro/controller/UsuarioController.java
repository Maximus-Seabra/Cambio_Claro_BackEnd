package com.cambioclaro.controller;

import com.cambioclaro.model.Usuario;
import com.cambioclaro.service.UsuarioService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController extends BaseController<Usuario> {

    public UsuarioController(UsuarioService service) {
        super(service, "/api/usuarios");
    }
}
