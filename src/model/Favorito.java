package model;

public class Favorito {
	private Pessoa pessoa;
	private Instituicao instituicao;
	
	public Favorito(Pessoa pessoa, Instituicao instituicao) {
		this.pessoa = pessoa;
		this.instituicao = instituicao;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Instituicao getInstituicao() {
		return instituicao;
	}

	public void setInstituicao(Instituicao instituicao) {
		this.instituicao = instituicao;
	}
	
}
