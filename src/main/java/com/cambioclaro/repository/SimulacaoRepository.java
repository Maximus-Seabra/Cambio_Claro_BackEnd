package com.cambioclaro.repository;

import com.cambioclaro.model.Simulacao;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SimulacaoRepository extends JpaRepository<Simulacao, Long> {

    List<Simulacao> findByUsuarioIdOrderByDataSimulacaoDesc(Long usuarioId);
}
