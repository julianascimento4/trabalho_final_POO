package service;

import model.Doacao;
import model.Campanha;
import dao.DoacaoDAO;

import java.util.ArrayList;

public class DoacaoService {

    private DoacaoDAO dao;

    public DoacaoService(DoacaoDAO dao) {
        this.dao = dao;
    }

    public boolean registrar(Doacao doacao) {
        if (doacao == null) {
            throw new IllegalArgumentException("Doação inválida!");
        }

        return dao.inserir(doacao);
    }

    public ArrayList<Doacao> listarPorCampanha(Campanha campanha) {
        if (campanha == null) {
            throw new IllegalArgumentException("Campanha inválida!");
        }

        return dao.listarPorCampanha(campanha);
    }
}