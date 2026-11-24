package com.cambioclaro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "artigos_educativos")
@Getter
@Setter
public class ArtigoEducativo extends BaseEntity {

    @NotBlank(message = "A pergunta é obrigatória")
    @Column(nullable = false, length = 200)
    private String pergunta;

    @NotBlank(message = "A resposta é obrigatória")
    @Column(nullable = false, length = 3000)
    private String resposta;

    @NotBlank(message = "A categoria é obrigatória")
    @Column(nullable = false, length = 60)
    private String categoria;
}
