package com.cambioclaro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "cotacoes")
@Getter
@Setter
public class Cotacao extends BaseEntity {

    @NotNull(message = "A moeda é obrigatória")
    @ManyToOne(optional = false)
    @JoinColumn(name = "moeda_id", nullable = false)
    private Moeda moeda;

    /** Quanto a instituição paga por 1 unidade da moeda (em R$). */
    @NotNull(message = "O valor de compra é obrigatório")
    @DecimalMin(value = "0.0001", message = "O valor de compra deve ser maior que zero")
    @Column(nullable = false, precision = 12, scale = 4)
    private BigDecimal valorCompra;

    /** Quanto a instituição cobra por 1 unidade da moeda (em R$). */
    @NotNull(message = "O valor de venda é obrigatório")
    @DecimalMin(value = "0.0001", message = "O valor de venda deve ser maior que zero")
    @Column(nullable = false, precision = 12, scale = 4)
    private BigDecimal valorVenda;

    @NotNull(message = "A data da cotação é obrigatória")
    @Column(nullable = false)
    private LocalDate dataCotacao;
}
