package service;

import model.Campanha;
import repository.CampanhaRepository;

import java.util.List;

public class CampanhaService {

    private CampanhaRepository repository;

    public CampanhaService(CampanhaRepository repository) {
        this.repository = repository;
    }

    public void cadastrar(Campanha campanha) {
        if (campanha == null) {
            throw new IllegalArgumentException("Campanha inválida!");
        }

        repository.salvar(campanha);
    }

    public List<Campanha> listar() {
        return repository.listar();
    }

    public void remover(Campanha campanha) {
        if (campanha == null) {
            throw new IllegalArgumentException("Campanha inválida!");
        }

        repository.remover(campanha);
    }
}