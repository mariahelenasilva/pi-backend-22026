package br.com.senaisp.bauru.projeto_integrador.models;

import java.time.LocalDate;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import br.com.senaisp.bauru.projeto_integrador.models.enums.EstadoItem;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusItem;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "item")
public class Item {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "aluno_id", nullable = false)
	private Aluno aluno;
	
	@Column(nullable = false, length = 100)
	private String nome;
	
	@Column(nullable = false)
	private String descricao;
	
	@Enumerated(EnumType.STRING)
	@JdbcTypeCode(SqlTypes.VARCHAR)
	@Column(name = "status_item", nullable = false, length = 50)
	private StatusItem statusItem;
	
	@Column(name = "data_cadastro", nullable = false)
	private LocalDate dataCadastro;
	
	@Enumerated(EnumType.STRING)
	@JdbcTypeCode(SqlTypes.VARCHAR)
	@Column(name = "estado_item", nullable = false, length = 50)
	private EstadoItem estadoItem;
	
	public Item() {
		
	}
	
	//constructor
	//não foi atualizado aqui, o tipos dos objetos
//	public Item(Long item_id, Long idCategoria, Long idAluno, String nome, String descricao, StatusItem status_item, 
//			LocalDate dataCadastro, String estado_item) {
//		this.item_id = item_id;
//		this.idCategoria = idCategoria;
//		this.idAluno = idAluno;
//		this.nome = nome;
//		this.descricao = descricao;
//		this.status_item = status_item;
//		this.dataCadastro = dataCadastro;
//		this.estado_item = estado_item;
//	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Categoria getCategoria() {
		return categoria;
	}
	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Aluno getAluno() {
		return aluno;
	}

	public void setAluno(Aluno aluno) {
		this.aluno = aluno;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public StatusItem getStatus_item() {
		return statusItem;
	}

	public void setStatus_item(StatusItem statusItem) {
		this.statusItem = statusItem;
	}

	public LocalDate getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(LocalDate dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	public EstadoItem getEstado_item() {
		return estadoItem;
	}

	public void setEstado_item(EstadoItem estadoItem) {
		this.estadoItem = estadoItem;
	}
}
