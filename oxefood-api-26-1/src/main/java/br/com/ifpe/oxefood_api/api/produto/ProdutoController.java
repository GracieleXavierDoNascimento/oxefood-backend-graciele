package br.com.ifpe.oxefood_api.api.produto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.ifpe.oxefood_api.modelo.produto.Produto;
import br.com.ifpe.oxefood_api.modelo.produto.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @PostMapping
    public Produto salvar(@RequestBody ProdutoRequest request) {

        Produto produto = request.build();

        return service.salvar(produto);
    }
}