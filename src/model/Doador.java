
package model;

// classe herança
public class Doador extends Pessoa {

    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

    // Construtor antigo: compatibilidade com DoacaoDAO
    public Doador(String nome, String cpf, String senha,
                  String telefone, String email, String endereco) {

        super(nome, cpf, senha, telefone, email);

        // Mantém o endereço completo no campo rua
        this.rua = endereco;
        this.numero = "";
        this.bairro = "";
        this.cidade = "";
        this.estado = "";
        this.cep = "";
    }

    // Construtor atual: endereço separado por campos
    public Doador(String nome, String cpf, String senha,
                  String telefone, String email, String rua,
                  String numero, String bairro, String cidade,
                  String estado, String cep) {

        super(nome, cpf, senha, telefone, email);

        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEndereco() {

        if (numero == null || numero.isEmpty()) {
            return rua == null ? "" : rua;
        }

        return rua + ", " + numero + " - " + bairro
                + ", " + cidade + " - " + estado
                + ", CEP: " + cep;
    }
}
