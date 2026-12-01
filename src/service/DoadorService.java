package service;

import model.Doador;
import dao.DoadorDAO;

import java.util.ArrayList;

public class DoadorService {

    private DoadorDAO dao;

    public DoadorService(DoadorDAO dao) {
        this.dao = dao;
    }

    public boolean cadastrar(Doador doador) {
        if (doador == null) {
            throw new IllegalArgumentException("Doador inválido!");
        }

        return dao.inserir(doador);
    }

    public ArrayList<Doador> listar() {
        return dao.listar();
    }

    public Doador buscarPorCpf(String cpf) {
        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF inválido!");
        }

        return dao.buscarPorCpf(cpf);
    }
}