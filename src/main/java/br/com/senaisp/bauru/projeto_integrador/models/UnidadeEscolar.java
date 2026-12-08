package br.com.senaisp.bauru.projeto_integrador.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "unidade_escolar")
public class UnidadeEscolar {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 100)
	private String cidade;
	
	@Column(nullable = false)
	private Long identificador;
	
	@Column(name = "nome_unidade", nullable = false, length = 160)
	private String nomeUnidade;
	
	@Column(nullable = false)
	private Boolean ativa;
	
	public UnidadeEscolar() {}
    
    public UnidadeEscolar(String cidade, Long identificador, String nomeUnidade, Boolean ativa) {
    	this.cidade = cidade;
        this.identificador = identificador;
        this.nomeUnidade = nomeUnidade;
        this.ativa = ativa;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCidade() {
		return cidade;
	}

	public void setCidade(String cidade) {
		this.cidade = cidade;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public String getNomeUnidade() {
		return nomeUnidade;
	}

	public void setNomeUnidade(String nomeUnidade) {
		this.nomeUnidade = nomeUnidade;
	}

	public Boolean getAtiva() {
		return ativa;
	}

	public void setAtiva(Boolean ativa) {
		this.ativa = ativa;
	}
}
