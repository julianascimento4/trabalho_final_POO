package util;

public class Validacao {

       public static boolean validarEmail(String email){
        return email != null && email.contains("@") && email.contains(".");
    }

    public static boolean validarTelefone(String telefone){
        return telefone != null && telefone.matches("\\d{10,11}");
    }
    public static boolean validarCPF(String cpf){
        return cpf != null && cpf.matches("\\d{11}");
    }
}
