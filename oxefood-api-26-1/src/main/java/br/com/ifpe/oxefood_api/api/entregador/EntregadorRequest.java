package br.com.ifpe.oxefood_api.api.entregador;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.com.ifpe.oxefood_api.modelo.entregador.Entregador;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EntregadorRequest {

    private String nome;
    private String cpf;
    private String rg;
    private LocalDate dataNascimento;
    private String foneCelular;
    private String foneFixo;
    private Integer qtdEntregasRealizadas;
    private BigDecimal valorPorFrete;
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String cep;
    private String uf;
    private String complemento;
    private Boolean ativo;

    public Entregador build() {
        return Entregador.builder()
                .nome(nome)
                .cpf(cpf)
                .rg(rg)
                .dataNascimento(dataNascimento)
                .foneCelular(foneCelular)
                .foneFixo(foneFixo)
                .qtdEntregasRealizadas(qtdEntregasRealizadas)
                .valorPorFrete(valorPorFrete)
                .rua(rua)
                .numero(numero)
                .bairro(bairro)
                .cidade(cidade)
                .cep(cep)
                .uf(uf)
                .complemento(complemento)
                .ativo(ativo)
                .build();
    }
}