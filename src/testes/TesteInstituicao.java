
package testes;

import dao.InstituicaoDAO;
import model.Instituicao;

public class TesteInstituicao {

    public static void main(String[] args) {

        InstituicaoDAO dao = new InstituicaoDAO();

        Instituicao instituicao =
            dao.buscarPorCnpj("12345678000199");

        if (instituicao != null) {
            System.out.println("INSTITUIÇÃO ENCONTRADA!");
            System.out.println("Nome: " + instituicao.getNome());
            System.out.println("CNPJ: " + instituicao.getCnpj());
        } else {
            System.out.println("INSTITUIÇÃO NÃO ENCONTRADA!");
        }
    }
}
