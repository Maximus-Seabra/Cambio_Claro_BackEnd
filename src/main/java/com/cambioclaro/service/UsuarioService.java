package com.cambioclaro.service;

import com.cambioclaro.model.Usuario;
import com.cambioclaro.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService extends BaseService<Usuario> {

    public UsuarioService(UsuarioRepository repository) {
        super(repository, "Usuário");
    }
}
