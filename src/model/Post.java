package model;

import java.time.LocalDate;

public class Post {
    private String idPost;
    private String conteudo;
    private LocalDate dataPost;
    private Campanha campanha;
	
	public Post (String idPPost, String conteudo,
			LocalDate dataPpost, Campanha campanha) {
		this.idPost = idPost;
		this.conteudo = conteudo;
		this.dataPost = dataPost;
		this.campanha = campanha;
	}
	

	public String getIdPost() {
		return idPost;
	}

	public void setIdPost(String idPostagem) {
		this.idPost = idPostagem;
	}

	public String getConteudo() {
		return conteudo;
	}

	public void setConteudo(String conteudo) {
		this.conteudo = conteudo;
	}

	public LocalDate getDataPost() {
		return dataPost;
	}

	public void setDataPost(LocalDate dataPublicacao) {
		this.dataPost = dataPost;
	}

	public Campanha getCampanha() {
		return campanha;
	}

	public void setCampanha(Campanha campanha) {
		this.campanha = campanha;
	}
}