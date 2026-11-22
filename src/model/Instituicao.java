package model;

public class Instituicao {
    private String nome;
    private String cnpj;
    private String tipo;
    private String endereco;
    private String finalidade;
    private String email;
    private String numero;

    public Instituicao(String nome, String cnpj, String tipo, String endereco, String finalidade, String email, String numero){
        this.nome = nome;
        this.cnpj = cnpj;
        this.tipo = tipo;
        this.endereco = endereco;
        this.finalidade = finalidade;
        this.email = email;
        this.numero = numero;
    }
    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public String getCnpj(){
        return cnpj;
    }
    public void setCnpj(String cnpj){
        this.cnpj = cnpj;
    }
    public String getTipo(){
        return tipo;
    }
    public void setTipo(String tipo){
        this.tipo = tipo;
    }
    public String getEndereco(){
        return endereco;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }
    public String getFinalidade(){
        return finalidade;
    }
    public void setFinalidade(String finalidade){
        this.finalidade = finalidade;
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
}
