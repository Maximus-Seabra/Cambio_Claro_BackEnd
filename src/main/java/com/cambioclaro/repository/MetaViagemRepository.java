package com.cambioclaro.repository;

import com.cambioclaro.model.MetaViagem;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MetaViagemRepository extends JpaRepository<MetaViagem, Long> {

    List<MetaViagem> findByUsuarioIdOrderByDataViagemAsc(Long usuarioId);
}
