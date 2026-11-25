package model;

import java.time.LocalDate;
import enums.SituacaoCampanha;

public class Campanha {
	private String idCampanha;
	private String titulo;
	private String descricao;
	private SituacaoCampanha situacao;
	private LocalDate dataInicio;
	private LocalDate prazo;
	private double metaArrecadacao;
	private double totalArrecadado;
	
	
	public Campanha(String idCampanha, String titulo, String descricao,
			SituacaoCampanha situacao, LocalDate dataInicio, LocalDate prazo, 
			double metaArrecadacao, double totalArrecadado) {
		this.idCampanha = idCampanha;
		this.titulo = titulo;
		this.descricao = descricao;
		this.situacao = situacao;
		this.dataInicio = dataInicio;
		this.prazo = prazo;
		this.metaArrecadacao = metaArrecadacao;
		this.totalArrecadado = 0.00;
	}


	public String getIdCampanha() {
		return idCampanha;
	}


	public void setIdCampanha(String idCampanha) {
		this.idCampanha = idCampanha;
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public String getDescricao() {
		return descricao;
	}


	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}


	public SituacaoCampanha getSituacao() {
		return situacao;
	}


	public void setSituacao(SituacaoCampanha situacao) {
		this.situacao = situacao;
	}


	public LocalDate getDataInicio() {
		return dataInicio;
	}


	public void setDataInicio(LocalDate dataInicio) {
		this.dataInicio = dataInicio;
	}


	public LocalDate getPrazo() {
		return prazo;
	}


	public void setPrazo(LocalDate prazo) {
		this.prazo = prazo;
	}


	public double getMetaArrecadacao() {
		return metaArrecadacao;
	}


	public void setMetaArrecadacao(double metaArrecadacao) {
		this.metaArrecadacao = metaArrecadacao;
	}
	
	public double getTotalArrecadado() {
	    return totalArrecadado;
	}
	

	public void registrarArrecadacao(double valor) {
		if (valor > 0) {
			totalArrecadado += valor;
		}
	}
		
}
