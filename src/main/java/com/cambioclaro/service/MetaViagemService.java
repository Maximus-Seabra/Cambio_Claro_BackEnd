package com.cambioclaro.service;

import com.cambioclaro.exception.RecursoNaoEncontradoException;
import com.cambioclaro.model.MetaViagem;
import com.cambioclaro.model.Moeda;
import com.cambioclaro.model.Usuario;
import com.cambioclaro.repository.MetaViagemRepository;
import com.cambioclaro.repository.MoedaRepository;
import com.cambioclaro.repository.UsuarioRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MetaViagemService extends BaseService<MetaViagem> {

    private final MetaViagemRepository metaRepository;
    private final UsuarioRepository usuarioRepository;
    private final MoedaRepository moedaRepository;

    public MetaViagemService(MetaViagemRepository repository,
                             UsuarioRepository usuarioRepository,
                             MoedaRepository moedaRepository) {
        super(repository, "Meta de viagem");
        this.metaRepository = repository;
        this.usuarioRepository = usuarioRepository;
        this.moedaRepository = moedaRepository;
    }

    @Override
    protected void prepararParaSalvar(MetaViagem meta) {
        Usuario usuario = usuarioRepository.findById(meta.getUsuario().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        Moeda moeda = moedaRepository.findById(meta.getMoeda().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Moeda não encontrada"));
        meta.setUsuario(usuario);
        meta.setMoeda(moeda);
        if (meta.getValorGuardadoReais() == null) {
            meta.setValorGuardadoReais(BigDecimal.ZERO);
        }
    }

    @Transactional(readOnly = true)
    public List<MetaViagem> listarPorUsuario(Long usuarioId) {
        return metaRepository.findByUsuarioIdOrderByDataViagemAsc(usuarioId);
    }
}
