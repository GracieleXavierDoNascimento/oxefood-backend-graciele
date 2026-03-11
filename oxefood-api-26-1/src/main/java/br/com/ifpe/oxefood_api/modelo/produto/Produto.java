package br.com.ifpe.oxefood_api.modelo.produto;

import java.math.BigDecimal;

import br.com.ifpe.oxefood_api.util.entity.EntidadeAuditavel;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Produto")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Produto<tempoEntregaMaximo> extends EntidadeAuditavel {

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(nullable = false, unique = true, length = 30)
    private String codigoProduto;

    @Column(nullable = false, length = 255)
    private String descricao;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal valorUnitario;

    @Column(nullable = false)
    private Integer tempoEntregaMinimo;

    @Column(nullable = false)
    private Integer tempoEntregaMaximo;
}