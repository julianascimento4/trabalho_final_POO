package model;

import java.time.LocalDate;
import enums.SituacaoCampanha;
import excecoes.ValorInvalidoException;
import java.util.ArrayList;

public class Campanha implements Exportavel{
	private String idCampanha;
	private String titulo;
	private String descricao;
	private double metaValor;
	private SituacaoCampanha situacao;
	private LocalDate dataInicio;
	private Instituicao instituicao;

	private ArrayList<Doacao> doacoes = new ArrayList<>();

	// Construtor vazio (usado ao ler o banco de dados)
	public Campanha() {}
	
	// Construtor completo: situação e arrecadado sem começam fixos
	public Campanha(String idCampanha, String titulo, String descricao, 
					LocalDate dataInicio, Instituicao instituicao, 
					double metaArrecadacao) {
		this.idCampanha = idCampanha;
		this.titulo = titulo;
		this.descricao = descricao;
		this.situacao = SituacaoCampanha.ATIVA;
		this.dataInicio = dataInicio;
		this.metaValor = metaArrecadacao;
		this.instituicao = instituicao;
	}
	
	// Sobrecarga de construtor: sem data, usa a data de hoje.
	public Campanha(String idCampanha, String titulo, String descricao,
					Instituicao instituicao, double metaValor) {
		this(idCampanha, titulo, descricao, LocalDate.now(), instituicao, metaValor);
	}
	
	public double getValorArrecadado() {
		double total = 0;
		for (Doacao d : doacoes) {
			total += d.getValor();
		}
		return total;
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

	public double getMetaValor() {
		return metaValor;
	}

	public void setMetaValor(double metaValor) {
		this.metaValor = metaValor;
	}
	
	public Instituicao getInstituicao() {
		return instituicao;
	}

	public void setInstituicao(Instituicao instituicao) {
		this.instituicao = instituicao;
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

	public void receberDoacao(Doacao doacao)  throws ValorInvalidoException {
		// Validacao da doacao
		if (doacao.getValor() <= 0) {
			throw new ValorInvalidoException("O valor da doação deve ser maior que zero.");
		}
		
		// Validação de campanha ativa
		if (this.situacao != SituacaoCampanha.ATIVA) {
			throw new ValorInvalidoException("Esta campanha não está mais recebendo doações.");
		}
		
		doacoes.add(doacao);
		atualizarSituacao();
	}
	
	private void atualizarSituacao() {
		if (getValorArrecadado() >= this.metaValor) {
			this.situacao = SituacaoCampanha.META_ATINGIDA;
		}
	}
	
	public void encerrar() {
		this.situacao = SituacaoCampanha.ENCERRADA;
	}
	
	public double calcularPercentual() {
		if (this.metaValor <= 0) {
			return 0;
		}
		return (getValorArrecadado() / this.metaValor) * 100;
	}

	public void setDoacoes(ArrayList<Doacao> doacoes) {
    	this.doacoes = doacoes;
	}

	// Sobreescrita de metodo abstrato da interface
	@Override
	public String paraTexto() {
		return "CAMPANHA | " + idCampanha + " | " + titulo
			+ " | meta: " + metaValor
			+ " | arrecadado: " + getValorArrecadado() 
			+ " | " + situacao;
	}
	
	@Override
	public String toString() {
		return "A campanha " + titulo + " já arrecadou " 
				+ getValorArrecadado() + " de " + metaValor + 
				" e encontra-se " + situacao;
	}
		
}
