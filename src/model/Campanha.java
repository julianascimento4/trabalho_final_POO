package model;

import java.time.LocalDate;
import enums.SituacaoCampanha;
import excecoes.ValorInvalidoException;

public class Campanha {
	private String idCampanha;
	private String titulo;
	private String descricao;
	private double metaValor;
	private double valorArrecadado;
	private SituacaoCampanha situacao;
	private LocalDate dataInicio;
	private Instituicao idInstituicao;
	private Instituicao instituicao;
	
	// Construtor vazio (usado ao ler o banco de dados)
	public Campanha() {}
	
	// Construtor completo: situação e arrecadado sem começam fixos
	public Campanha(String idCampanha, String titulo, String descricao, 
					LocalDate dataInicio, Instituicao idInstituicao, 
					double metaArrecadacao) {
		this.idCampanha = idCampanha;
		this.titulo = titulo;
		this.descricao = descricao;
		this.situacao = SituacaoCampanha.ATIVA;
		this.dataInicio = dataInicio;
		this.metaValor = metaArrecadacao;
		this.valorArrecadado = 0.00;
		this.idInstituicao = idInstituicao;
	}
	
	// Sobrecarga de construtor: sem data, usa a data de hoje.
	public Campanha(String idCampanha, String titulo, String descricao,
					Instituicao instituicao, double metaValor) {
		this(idCampanha, titulo, descricao, LocalDate.now(), instituicao, metaValor);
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

	public double getValorArrecadado() {
		return valorArrecadado;
	}

	
	public Instituicao getInstituicao() {
		return instituicao;
	}

	public void setInstituicao(Instituicao instituicao) {
		this.instituicao = instituicao;
	}

	// Usado apenas pelo DAO ao montar a campanha lida do banco
	public void setValorArrecadado(double valorArrecadado) {
		this.valorArrecadado = valorArrecadado;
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

	public Instituicao getIdInstituicao() {
		return idInstituicao;
	}

	public void setIdInstituicao(Instituicao idInstituicao) {
		this.idInstituicao = idInstituicao;
	}
	

	public void receberDoacao(double valor)  throws ValorInvalidoException {
		// Validacao da doacao
		if (valor <= 0) {
			throw new ValorInvalidoException("O valor da doação deve ser maior que zero.");
		}
		
		// Validação de campanha ativa
		if (this.situacao != SituacaoCampanha.ATIVA) {
			throw new ValorInvalidoException("Esta campanha não está mais recebendo doações.");
		}
		
		this.valorArrecadado += valor;
		atualizarSituacao();
	}
	
	private void atualizarSituacao() {
		if (this.valorArrecadado >= this.metaValor) {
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
		return (this.valorArrecadado / this.metaValor) * 100;
	}
	
	@Override
	public String toString() {
		return "A campanha " + titulo + " já arrecadou " 
				+ valorArrecadado + " de " + metaValor + 
				" e encontra-se " + situacao;
	}
		
}
