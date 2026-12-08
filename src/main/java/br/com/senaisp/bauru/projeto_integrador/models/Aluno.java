package br.com.senaisp.bauru.projeto_integrador.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "aluno")
public class Aluno {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idunidade_escolar", nullable = false)
	private UnidadeEscolar unidadeEscolar;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false, length = 100)
	private String usuario;
	
	@Column(nullable = false, length = 100)
	private String email;
	
	@Column(name = "senha_hash", nullable = false)
	private String senha;
	
	@Column(name = "url_foto", length = 100)
	private String urlFoto;
	
	@Column(nullable = false)
	private Boolean ativo;
	
	public Aluno() {
	}
	
	//constructor
	public Aluno(Long id, UnidadeEscolar unidadeEscolar, String nome, String usuario, 
			String email, String senha, String urlFoto, Boolean ativo) {
		this.id = id;
		this.unidadeEscolar = unidadeEscolar;
		this.nome = nome;
		this.usuario = usuario;
		this.email = email;
		this.senha = senha;
		this.urlFoto = urlFoto;
		this.ativo = ativo;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UnidadeEscolar getUnidadeEscolar() {
		return unidadeEscolar;
	}

	public void setUnidadeEscolar(UnidadeEscolar unidadeEscolar) {
		this.unidadeEscolar = unidadeEscolar;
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

	public String getUrlFoto() {
		return urlFoto;
	}

	public void setUrlFoto_perfil(String urlFoto) {
		this.urlFoto = urlFoto;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}
}
