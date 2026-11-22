package model;

import java.time.LocalDate;

public class DoacaoFinanceira extends Doacao {
    private double valor;

    public DoacaoFinanceira(Doador doador, Campanha campanha, LocalDate data, String descricao, double valor){
        super(doador, campanha, data, descricao);
        this.valor = valor;
    }
    public double getValor(){
        return valor;
    }
    public void setValor(double valor){
        this.valor = valor;
    }
}
