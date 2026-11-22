package model;

import java.time.LocalDate;

public abstract class Doacao {
    private int id;
    private Doador doador;
    private Campanha campanha;
    private LocalDate data;
    private String descricao;

    public Doacao(Doador doador, Campanha campanha, LocalDate data, String descricao){
        this.doador = doador;
        this.campanha = campanha;
        this.data = data;
        this.descricao = descricao;
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public Doador getDoador(){
        return doador;
    }
    public void setDoador(Doador doador){
        this.doador = doador;
    }
    public Campanha getCampanha(){
        return campanha;
    }
    public void setCampanha(Campanha campanha){
        this.campanha = campanha;
    }
    public LocalDate getData(){
        return data;
    }
    public void setData(LocalDate data){
        this.data = data;
    }
    public String getDescricao(){
        return descricao;
    }
    public void setDescricao(String descricao){
        this.descricao = descricao;
    }
}
