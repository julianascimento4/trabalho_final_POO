package model;

public class Doador {
    private String nome;
    private String cpfCnpj;
    private String email;
    private String numero;
    private String endereco;
    
    
    public Doador(String nome, String cpfCnpj, String email, String numero, String endereco ){
        this.nome = nome;
        this.cpfCnpj = cpfCnpj;
        this.email = email;
        this.numero = numero;
        this.endereco = endereco;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
      public String getCpfCnpj(){
        return cpfCnpj;
    }
    public void setCpfCnpj(String cpfCnpj){
        this.cpfCnpj = cpfCnpj;
    }
      public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
      public String getNumero(){
        return numero;
    }
    public void setNumero(String numero){
        this.numero = numero;
    }
      public String getEndereco(){
        return endereco;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }
}
