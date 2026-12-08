package br.com.senaisp.bauru.projeto_integrador.models;

import java.time.LocalDate;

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
@Table(name = "mensagens")
public class Mensagens {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idchat", nullable = false)
    private Chat chat;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "idaluno", nullable = false)
	private Aluno aluno;
	
	@Column(nullable = false)
	private String texto;
	
	@Column(name = "data_mensagem", nullable = false)
	private LocalDate dataMensagem;
	
	public Mensagens() {
	}
	
	public Mensagens(Chat chat, Aluno aluno, String texto, LocalDate dataMensagem) {
		this.chat = chat;
		this.aluno = aluno;
		this.texto = texto;
		this.dataMensagem = dataMensagem;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Chat getChat() {
		return chat;
	}

	public void setChat(Chat chat) {
		this.chat = chat;
	}

	public Aluno getAluno() {
		return aluno;
	}

	public void setAluno(Aluno aluno) {
		this.aluno = aluno;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public LocalDate getDataMensagem() {
		return dataMensagem;
	}

	public void setDataMensagem(LocalDate dataMensagem) {
		this.dataMensagem = dataMensagem;
	}
	
	
	
	
}
