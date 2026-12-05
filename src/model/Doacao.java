package model;

import java.time.LocalDate;

public class Doacao implements Exportavel{
    private String id;
    private Doador doador;
    private Campanha campanha;
    private LocalDate data;
    private String descricao;
    private double valor;

    public Doacao(Doador doador, Campanha campanha, LocalDate data, 
                String descricao, double valor){
        this.doador = doador;
        this.campanha = campanha;
        this.data = data;
        this.descricao = descricao;
        this.valor = valor;
        totalDoacoes++;
        // cria id com formato de D+horario+quantidade de doações
        this.id = "D" + System.currentTimeMillis() + "-" + totalDoacoes;
    }
    //metodo statico privado
    private static int totalDoacoes = 0;

    // implementação publia de metodo statico
    public static int getTotalDoacoes() {
        return totalDoacoes;
    }

    public String getId(){
        return id;
    }
    public void setId(String id){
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
    public double getValor() {
        return valor;
    }
    public void setValor(double valor) {
        this.valor = valor;
    }

    //Sobrescrita de metodo, original da interface
    @Override 
    public String paraTexto() {
        return "DOACAO | " + id + " | " + doador.getNome() 
            + " | valor: " + valor
            + " | data: " + data
            + " | campanha: " + campanha.getTitulo(); 
    }
}
