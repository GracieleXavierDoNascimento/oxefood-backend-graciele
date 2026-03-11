package br.com.ifpe.oxefood_api.api.produto;

import java.math.BigDecimal;

import br.com.ifpe.oxefood_api.modelo.produto.Produto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProdutoRequest {

    private String titulo;
    private String codigoProduto;
    private String descricao;
    private BigDecimal valorUnitario;
    private Integer tempoEntregaMinimo;
    private Integer tempoEntregaMaximo;

    public Produto build() {
        return Produto.builder()
                .titulo(titulo)
                .codigoProduto(codigoProduto)
                .descricao(descricao)
                .valorUnitario(valorUnitario)
                .tempoEntregaMinimo(tempoEntregaMinimo)
                .tempoEntregaMaximo(tempoEntregaMaximo)
                .build();
    }
}