package br.com.senaisp.bauru.projeto_integrador.models;

import java.time.LocalDateTime;

public class Item {

	private int item_id;
	//id categoria
	//id aluno
	private String nome;
	private String descricao;
	private String status_item;
	private LocalDateTime data_cadastro;
	private String estado_item;
	
	//constructor
	public Item(int item_id, String nome, String descricao, String status_item, 
			LocalDateTime data_cadastro, String estado_item) {
		this.item_id = item_id;
		this.nome = nome;
		this.descricao = descricao;
		this.status_item = status_item;
		this.data_cadastro = data_cadastro;
		this.estado_item = estado_item;
	}

	public int getItem_id() {
		return item_id;
	}

	public void setItem_id(int item_id) {
		this.item_id = item_id;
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

	public String getStatus_item() {
		return status_item;
	}

	public void setStatus_item(String status_item) {
		this.status_item = status_item;
	}

	public LocalDateTime getData_cadastro() {
		return data_cadastro;
	}

	public void setData_cadastro(LocalDateTime data_cadastro) {
		this.data_cadastro = data_cadastro;
	}

	public String getEstado_item() {
		return estado_item;
	}

	public void setEstado_item(String estado_item) {
		this.estado_item = estado_item;
	}
}
