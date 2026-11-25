package model;

import java.time.LocalDate;

public class Certificado {
	private String idCertificado;
	private LocalDate dataEmissao;
	private Doacao doacao;
	// Não foi adicionado doador, por considerar que
	// doação ja esta ligada a um doador
	
	public Certificado(String idCertificado, LocalDate dataEmissao,
						Doacao doacao) {
		this.idCertificado = idCertificado;
		this.dataEmissao = dataEmissao;
		this.doacao = doacao;
	}

	public String getIdCertificado() {
		return idCertificado;
	}

	public void setIdCertificado(String idCertificado) {
		this.idCertificado = idCertificado;
	}

	public LocalDate getDataEmissao() {
		return dataEmissao;
	}

	public void setDataEmissao(LocalDate dataEmissao) {
		this.dataEmissao = dataEmissao;
	}

	public Doacao getDoacao() {
		return doacao;
	}

	public void setDoacao(Doacao doacao) {
		this.doacao = doacao;
	}
	
}
