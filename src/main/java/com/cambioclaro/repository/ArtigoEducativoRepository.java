package com.cambioclaro.repository;

import com.cambioclaro.model.ArtigoEducativo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtigoEducativoRepository extends JpaRepository<ArtigoEducativo, Long> {

    List<ArtigoEducativo> findByCategoriaIgnoreCase(String categoria);
}
