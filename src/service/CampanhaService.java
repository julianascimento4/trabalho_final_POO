package service;

import model.Campanha;
import dao.CampanhaDAO;

import java.util.ArrayList;

public class CampanhaService {

    private CampanhaDAO dao;

    public CampanhaService(CampanhaDAO dao) {
        this.dao = dao;
    }

    public boolean cadastrar(Campanha campanha) {
        if (campanha == null) {
            throw new IllegalArgumentException("Campanha inválida!");
        }

        return dao.inserir(campanha);
    }

    public ArrayList<Campanha> listar() {
        return dao.listar();
    }
}