package service;

import model.Doacao;
import repository.DoacaoRepository;

import java.util.List;

public class DoacaoService {

    private DoacaoRepository repository;

    public DoacaoService(DoacaoRepository repository) {
        this.repository = repository;
    }

    public void registrar(Doacao doacao) {
        if (doacao == null) {
            throw new IllegalArgumentException("Doação inválida!");
        }

        repository.salvar(doacao);
    }

    public List<Doacao> listar() {
        return repository.listar();
    }

    public void remover(Doacao doacao) {
        if (doacao == null) {
            throw new IllegalArgumentException("Doação inválida!");
        }

        repository.remover(doacao);
    }
}