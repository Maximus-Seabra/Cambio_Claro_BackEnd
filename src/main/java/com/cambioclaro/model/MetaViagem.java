package com.cambioclaro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "metas_viagem")
@Getter
@Setter
public class MetaViagem extends BaseEntity {

    @NotNull(message = "O usuário é obrigatório")
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @NotNull(message = "A moeda é obrigatória")
    @ManyToOne(optional = false)
    @JoinColumn(name = "moeda_id", nullable = false)
    private Moeda moeda;

    @NotBlank(message = "O destino é obrigatório")
    @Column(nullable = false, length = 100)
    private String destino;

    /** Quanto a pessoa quer ter na moeda estrangeira. */
    @NotNull(message = "O valor da meta é obrigatório")
    @DecimalMin(value = "0.01", message = "O valor da meta deve ser maior que zero")
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorMeta;

    /** Quanto já foi guardado, em reais. */
    @DecimalMin(value = "0.0", message = "O valor guardado não pode ser negativo")
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorGuardadoReais = BigDecimal.ZERO;

    @NotNull(message = "A data da viagem é obrigatória")
    @Column(nullable = false)
    private LocalDate dataViagem;
}
