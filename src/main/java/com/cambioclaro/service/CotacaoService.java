package com.cambioclaro.service;

import com.cambioclaro.exception.RecursoNaoEncontradoException;
import com.cambioclaro.exception.RegraDeNegocioException;
import com.cambioclaro.model.Cotacao;
import com.cambioclaro.model.Moeda;
import com.cambioclaro.repository.CotacaoRepository;
import com.cambioclaro.repository.MoedaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CotacaoService extends BaseService<Cotacao> {

    private final CotacaoRepository cotacaoRepository;
    private final MoedaRepository moedaRepository;

    public CotacaoService(CotacaoRepository repository, MoedaRepository moedaRepository) {
        super(repository, "Cotação");
        this.cotacaoRepository = repository;
        this.moedaRepository = moedaRepository;
    }

    @Override
    protected void prepararParaSalvar(Cotacao cotacao) {
        Moeda moeda = moedaRepository.findById(cotacao.getMoeda().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Moeda não encontrada"));
        cotacao.setMoeda(moeda);
        if (cotacao.getValorVenda().compareTo(cotacao.getValorCompra()) < 0) {
            throw new RegraDeNegocioException("O valor de venda não pode ser menor que o valor de compra.");
        }
    }

    @Transactional(readOnly = true)
    public List<Cotacao> listarPorMoeda(Long moedaId) {
        return cotacaoRepository.findByMoedaIdOrderByDataCotacaoDesc(moedaId);
    }

    @Transactional(readOnly = true)
    public Cotacao ultimaDaMoeda(Long moedaId) {
        return cotacaoRepository.findFirstByMoedaIdOrderByDataCotacaoDescIdDesc(moedaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Não há cotação cadastrada para esta moeda."));
    }
}
