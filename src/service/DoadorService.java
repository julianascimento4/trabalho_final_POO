package service;

import model.Doador;
import repository.DoadorRepository;

import java.util.List;

public class DoadorService {

    private DoadorRepository repository;

    public DoadorService(DoadorRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Doador doador) {
        if (doador == null) {
            throw new IllegalArgumentException("Doador inválido!");
        }

        repository.salvar(doador);
    }

    public List<Doador> listar() {
        return repository.listar();
    }

    public void remover(Doador doador) {
        if (doador == null) {
            throw new IllegalArgumentException("Doador inválido!");
        }

        repository.remover(doador);
    }
}