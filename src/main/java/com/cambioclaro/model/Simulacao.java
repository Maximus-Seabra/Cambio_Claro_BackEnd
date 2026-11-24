package com.cambioclaro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Simulação de compra de moeda estrangeira.
 * Os campos calculados (cotação, IOF, total) são preenchidos pelo servidor.
 */
@Entity
@Table(name = "simulacoes")
@Getter
@Setter
public class Simulacao extends BaseEntity {

    @NotNull(message = "O usuário é obrigatório")
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @NotNull(message = "A moeda é obrigatória")
    @ManyToOne(optional = false)
    @JoinColumn(name = "moeda_id", nullable = false)
    private Moeda moeda;

    @NotNull(message = "A forma de pagamento é obrigatória")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FormaPagamento formaPagamento;

    /** Quantidade de moeda estrangeira que a pessoa quer comprar. */
    @NotNull(message = "O valor em moeda estrangeira é obrigatório")
    @DecimalMin(value = "0.01", message = "O valor deve ser maior que zero")
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal valorMoeda;

    /** Spread cobrado pela instituição sobre a cotação, em % (opcional, padrão 0). */
    @DecimalMin(value = "0.0", message = "O spread não pode ser negativo")
    @Column(precision = 6, scale = 2)
    private BigDecimal spreadPercentual;

    // ----- calculados pelo servidor -----
    @Column(precision = 12, scale = 4)
    private BigDecimal cotacaoUtilizada;

    @Column(precision = 6, scale = 2)
    private BigDecimal iofPercentual;

    @Column(precision = 14, scale = 2)
    private BigDecimal valorSemTaxas;

    @Column(precision = 14, scale = 2)
    private BigDecimal valorSpread;

    @Column(precision = 14, scale = 2)
    private BigDecimal valorIof;

    @Column(precision = 14, scale = 2)
    private BigDecimal totalReais;

    @Column(nullable = false)
    private LocalDateTime dataSimulacao;
}
