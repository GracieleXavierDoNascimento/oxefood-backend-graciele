package br.com.ifpe.oxefood_api.api.entregador;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import br.com.ifpe.oxefood_api.modelo.entregador.Entregador;
import br.com.ifpe.oxefood_api.modelo.entregador.EntregadorService;

@RestController
@RequestMapping("/entregadores")
public class EntregadorController {

    @Autowired
    private EntregadorService service;

    @PostMapping
    public Entregador salvar(@RequestBody EntregadorRequest request) {
        Entregador entregador = request.build();
        return service.salvar(entregador);
    }

    @GetMapping
    public List<Entregador> listarTodos() {
        return service.listarTodos();
    }
}