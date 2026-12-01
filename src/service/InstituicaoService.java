package service;

import model.Instituicao;
import dao.InstituicaoDAO;

import java.util.ArrayList;

public class InstituicaoService {

    private InstituicaoDAO dao;

    public InstituicaoService(InstituicaoDAO dao) {
        this.dao = dao;
    }

    public boolean cadastrar(Instituicao instituicao) {
        if (instituicao == null) {
            throw new IllegalArgumentException("Instituição inválida!");
        }

        return dao.inserir(instituicao);
    }

    public ArrayList<Instituicao> listar() {
        return dao.listar();
    }

    public Instituicao buscarPorCnpj(String cnpj) {
        if (cnpj == null || cnpj.isEmpty()) {
            throw new IllegalArgumentException("CNPJ inválido!");
        }

        return dao.buscarPorCnpj(cnpj);
    }
}