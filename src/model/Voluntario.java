package model;

import java.time.LocalDate;

public class Voluntario extends Pessoa {

    private LocalDate dataNascimento;
    private String habilidades;
    private String funcao;

    public Voluntario(String nome, String cpf, String telefone, String email,
                      LocalDate dataNascimento, String habilidades, String funcao) {

        super(nome, cpf, telefone, email);

        this.dataNascimento = dataNascimento;
        this.habilidades = habilidades;
        this.funcao = funcao;
    }
    public Voluntario(String nome, String cpf, String telefone, String email) {
        super(nome, cpf, telefone, email);
    }
    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getHabilidades() {
        return habilidades;
    }

    public void setHabilidades(String habilidades) {
        this.habilidades = habilidades;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }
}