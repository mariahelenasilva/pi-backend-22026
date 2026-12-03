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
	
	@Column(nullable = false)
	private String cidade;
	
	@Column(nullable = false)
	private Long identificador;
	
	@Column(name = "nome_unidade", nullable = false)
	private String nomeUnidade;
	
	@Column(nullable = false)
	private Boolean ativa;
}
