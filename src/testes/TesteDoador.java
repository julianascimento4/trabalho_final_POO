
package testes;

import dao.DoadorDAO;
import model.Doador;

public class TesteDoador {

    public static void main(String[] args) {

        DoadorDAO dao = new DoadorDAO();

        Doador doador = dao.buscarPorCpf("22233344455");

        if (doador != null) {
            System.out.println("DOADOR ENCONTRADO!");
            System.out.println("Nome: " + doador.getNome());
            System.out.println("CPF: " + doador.getCpf());
            System.out.println("Senha cadastrada? " +
                (doador.getSenha() != null && !doador.getSenha().isEmpty()));
        } else {
            System.out.println("DOADOR NÃO ENCONTRADO!");
        }
    }
}

