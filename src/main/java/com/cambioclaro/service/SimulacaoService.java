package com.cambioclaro.service;

import com.cambioclaro.exception.RecursoNaoEncontradoException;
import com.cambioclaro.exception.RegraDeNegocioException;
import com.cambioclaro.model.Cotacao;
import com.cambioclaro.model.FormaPagamento;
import com.cambioclaro.model.Moeda;
import com.cambioclaro.model.Simulacao;
import com.cambioclaro.model.Usuario;
import com.cambioclaro.repository.CotacaoRepository;
import com.cambioclaro.repository.MoedaRepository;
import com.cambioclaro.repository.SimulacaoRepository;
import com.cambioclaro.repository.UsuarioRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Regra de negócio central: calcula quanto custa, em reais, comprar uma quantia de moeda estrangeira.
 *
 * valorSemTaxas = valorMoeda x cotação de venda mais recente
 * valorSpread   = valorSemTaxas x spread%
 * valorIof      = (valorSemTaxas + valorSpread) x IOF% da forma de pagamento
 * totalReais    = valorSemTaxas + valorSpread + valorIof
 */
@Service
public class SimulacaoService extends BaseService<Simulacao> {

    private static final BigDecimal CEM = BigDecimal.valueOf(100);

    private final SimulacaoRepository simulacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final MoedaRepository moedaRepository;
    private final CotacaoRepository cotacaoRepository;

    private final BigDecimal iofEspecie;
    private final BigDecimal iofCartao;
    private final BigDecimal iofContaGlobal;

    public SimulacaoService(SimulacaoRepository repository,
                            UsuarioRepository usuarioRepository,
                            MoedaRepository moedaRepository,
                            CotacaoRepository cotacaoRepository,
                            @Value("${cambio.iof.especie}") BigDecimal iofEspecie,
                            @Value("${cambio.iof.cartao}") BigDecimal iofCartao,
                            @Value("${cambio.iof.conta-global}") BigDecimal iofContaGlobal) {
        super(repository, "Simulação");
        this.simulacaoRepository = repository;
        this.usuarioRepository = usuarioRepository;
        this.moedaRepository = moedaRepository;
        this.cotacaoRepository = cotacaoRepository;
        this.iofEspecie = iofEspecie;
        this.iofCartao = iofCartao;
        this.iofContaGlobal = iofContaGlobal;
    }

    @Override
    protected void prepararParaSalvar(Simulacao s) {
        Usuario usuario = usuarioRepository.findById(s.getUsuario().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        Moeda moeda = moedaRepository.findById(s.getMoeda().getId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Moeda não encontrada"));
        Cotacao cotacao = cotacaoRepository.findFirstByMoedaIdOrderByDataCotacaoDescIdDesc(moeda.getId())
                .orElseThrow(() -> new RegraDeNegocioException(
                        "Não há cotação cadastrada para " + moeda.getCodigo() + ". Cadastre uma cotação antes de simular."));

        s.setUsuario(usuario);
        s.setMoeda(moeda);

        BigDecimal spread = s.getSpreadPercentual() == null ? BigDecimal.ZERO : s.getSpreadPercentual();
        s.setSpreadPercentual(spread);

        BigDecimal iofPct = iofDa(s.getFormaPagamento());
        BigDecimal semTaxas = s.getValorMoeda().multiply(cotacao.getValorVenda()).setScale(2, RoundingMode.HALF_UP);
        BigDecimal valorSpread = semTaxas.multiply(spread).divide(CEM, 2, RoundingMode.HALF_UP);
        BigDecimal valorIof = semTaxas.add(valorSpread).multiply(iofPct).divide(CEM, 2, RoundingMode.HALF_UP);

        s.setCotacaoUtilizada(cotacao.getValorVenda());
        s.setIofPercentual(iofPct);
        s.setValorSemTaxas(semTaxas);
        s.setValorSpread(valorSpread);
        s.setValorIof(valorIof);
        s.setTotalReais(semTaxas.add(valorSpread).add(valorIof));
        s.setDataSimulacao(LocalDateTime.now());
    }

    private BigDecimal iofDa(FormaPagamento forma) {
        return switch (forma) {
            case ESPECIE -> iofEspecie;
            case CARTAO -> iofCartao;
            case CONTA_GLOBAL -> iofContaGlobal;
        };
    }

    @Transactional(readOnly = true)
    public List<Simulacao> listarPorUsuario(Long usuarioId) {
        return simulacaoRepository.findByUsuarioIdOrderByDataSimulacaoDesc(usuarioId);
    }
}
