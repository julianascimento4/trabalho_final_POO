package model;

public class Instituicao {
    private String nome;
    private String cnpj;
    private String senha;
    private String endereco;
    private String email;
    private String telefone;

    public Instituicao(String nome, String cnpj, String senha, String endereco, 
                    String email, String numero){
    	this.nome = nome;
        this.cnpj = cnpj;
        this.senha = senha;
        this.endereco = endereco;
        this.email = email;
        this.telefone = numero;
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
    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }
    public String getEndereco(){
        return endereco;
    }
    public void setEndereco(String endereco){
        this.endereco = endereco;
    }
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
      public String getTelefone(){
        return telefone;
    }
    public void setTelefone(String numero){
        this.telefone = numero;
    }
}
