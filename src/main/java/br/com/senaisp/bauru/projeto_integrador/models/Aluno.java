package br.com.senaisp.bauru.projeto_integrador.models;

public class Aluno {

	private int id;
	private int unidade_escolar;
	private String nome;
	private String usuario;
	private String email;
	private String senha;
	private String url_foto_perfil;
	private Boolean ativo;
	
	public Aluno() {
	}
	
	//constructor
	public Aluno(int id, int unidade_escolar, String nome, String usuario, 
			String email, String senha, String url_foto_perfil, Boolean ativo) {
		this.id = id;
		this.unidade_escolar = unidade_escolar;
		this.nome = nome;
		this.usuario = usuario;
		this.email = email;
		this.senha = senha;
		this.url_foto_perfil = url_foto_perfil;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getUnidade_escolar() {
		return unidade_escolar;
	}

	public void setUnidade_escolar(int unidade_escolar) {
		this.unidade_escolar = unidade_escolar;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getUrl_foto_perfil() {
		return url_foto_perfil;
	}

	public void setUrl_foto_perfil(String url_foto_perfil) {
		this.url_foto_perfil = url_foto_perfil;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
}
