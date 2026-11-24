package com.cambioclaro.config;

import com.cambioclaro.model.ArtigoEducativo;
import com.cambioclaro.model.Moeda;
import com.cambioclaro.repository.ArtigoEducativoRepository;
import com.cambioclaro.repository.MoedaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Carga inicial (somente se as tabelas estiverem vazias): moedas e artigos educativos.
 * Os valores de cotação NÃO são pré-cadastrados: devem ser lançados pelo usuário/equipe,
 * pois mudam todos os dias (consulte a cotação oficial em bcb.gov.br).
 */
@Configuration
public class DadosIniciais {

    @Bean
    CommandLineRunner carregar(MoedaRepository moedas, ArtigoEducativoRepository artigos) {
        return args -> {
            if (moedas.count() == 0) {
                moedas.save(moeda("USD", "Dólar americano", "US$"));
                moedas.save(moeda("EUR", "Euro", "€"));
                moedas.save(moeda("GBP", "Libra esterlina", "£"));
                moedas.save(moeda("ARS", "Peso argentino", "$"));
            }
            if (artigos.count() == 0) {
                artigos.save(artigo("O que é câmbio?", "Câmbio",
                        "Câmbio é a troca de uma moeda por outra, por exemplo reais por dólares. Ela acontece sempre que "
                                + "você compra moeda estrangeira para viajar, paga uma compra internacional ou recebe dinheiro do exterior."));
                artigos.save(artigo("O que é taxa de câmbio?", "Câmbio",
                        "A taxa de câmbio é o preço de uma moeda em relação a outra. Se o dólar está cotado a R$ 5,00, "
                                + "você paga cinco reais por cada dólar. Ela varia ao longo do tempo e entre instituições."));
                artigos.save(artigo("O que é spread cambial?", "Câmbio",
                        "Spread é a diferença entre o preço pelo qual a instituição compra e o preço pelo qual ela vende a moeda, "
                                + "somada à margem que ela cobra. Quanto maior o spread, mais caro fica converter o seu dinheiro. "
                                + "Vale comparar o valor final entre instituições."));
                artigos.save(artigo("O que é IOF em operações de câmbio?", "Impostos",
                        "O IOF é um imposto federal que incide sobre operações de câmbio. A alíquota depende do tipo de operação "
                                + "(espécie, cartão, conta global etc.) e pode mudar. Confirme sempre a alíquota vigente no site da Receita Federal."));
                artigos.save(artigo("Como comparar o custo de comprar moeda?", "Dicas",
                        "Compare o valor total em reais (cotação + spread + IOF) e não apenas a cotação anunciada. "
                                + "O simulador do Câmbio Claro faz essa conta para você nas três formas: espécie, cartão e conta global."));
            }
        };
    }

    private Moeda moeda(String codigo, String nome, String simbolo) {
        Moeda m = new Moeda();
        m.setCodigo(codigo);
        m.setNome(nome);
        m.setSimbolo(simbolo);
        return m;
    }

    private ArtigoEducativo artigo(String pergunta, String categoria, String resposta) {
        ArtigoEducativo a = new ArtigoEducativo();
        a.setPergunta(pergunta);
        a.setCategoria(categoria);
        a.setResposta(resposta);
        return a;
    }
}
