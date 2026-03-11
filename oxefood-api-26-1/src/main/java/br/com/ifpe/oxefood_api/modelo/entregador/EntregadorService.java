package br.com.ifpe.oxefood_api.modelo.entregador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EntregadorService {

    @Autowired
    private EntregadorRepository repository;

    public Entregador salvar(Entregador entregador) {
        return repository.save(entregador);
    }

    public List<Entregador> listarTodos() {
        return repository.findAll();
    }
}