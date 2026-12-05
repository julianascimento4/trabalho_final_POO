package model;

// classe herança
public class Doador extends Pessoa {
    private String endereco;
    
    
    public Doador(String nome, String cpf, String senha, String telefone, String email, String endereco ){
        super(nome, cpf, senha, telefone, email);
        this.endereco = endereco;
    }
      public String getEndereco(){
        return endereco;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }
}
