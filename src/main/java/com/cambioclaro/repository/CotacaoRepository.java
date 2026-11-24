package com.cambioclaro.repository;

import com.cambioclaro.model.Cotacao;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CotacaoRepository extends JpaRepository<Cotacao, Long> {

    List<Cotacao> findByMoedaIdOrderByDataCotacaoDesc(Long moedaId);

    Optional<Cotacao> findFirstByMoedaIdOrderByDataCotacaoDescIdDesc(Long moedaId);
}
