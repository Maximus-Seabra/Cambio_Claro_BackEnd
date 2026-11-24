package com.cambioclaro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "moedas")
@Getter
@Setter
public class Moeda extends BaseEntity {

    /** Código ISO 4217, ex.: USD, EUR, ARS. */
    @NotBlank(message = "O código é obrigatório")
    @Size(min = 3, max = 3, message = "O código deve ter 3 letras (ex.: USD)")
    @Column(nullable = false, unique = true, length = 3)
    private String codigo;

    @NotBlank(message = "O nome é obrigatório")
    @Column(nullable = false, length = 80)
    private String nome;

    @NotBlank(message = "O símbolo é obrigatório")
    @Column(nullable = false, length = 8)
    private String simbolo;
}
