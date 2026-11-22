package model;

import java.time.LocalDate;

public class DoacaoMaterial extends Doacao {
    private String nomeItem;
    private int quantidade;

    public DoacaoMaterial(Doador doador, Campanha campanha, LocalDate data, String descricao, String nomeItem, int quantidade){
        super(doador, campanha, data, descricao);
        this.nomeItem = nomeItem;
        this.quantidade = quantidade;
    }
    public String getNomeItem(){
        return nomeItem;
    }
    public void setNomeItem(String nomeItem){
        this.nomeItem = nomeItem;
    }
     public int getQuantidade(){
        return quantidade;
    }
    public void setQuantidade(int quantidade){
        this.quantidade = quantidade;
    }
}
