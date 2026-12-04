package br.com.senaisp.bauru.projeto_integrador.models;

import java.time.LocalDate;

import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusTroca;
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
@Table(name = "troca")
public class Troca {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "idmatch", nullable = false)
    private Match match;
	
	@Column(name = "data_troca")
	private LocalDate dataTroca;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "status_troca")
	private StatusTroca statusTroca;
	
	public Troca() {
	}
	
	public Troca(Match match, LocalDate dataTroca, StatusTroca statusTroca) {
		this.match = match;
		this.dataTroca = dataTroca;
		this.statusTroca = statusTroca;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Match getMatch() {
		return match;
	}

	public void setMatch(Match match) {
		this.match = match;
	}

	public LocalDate getDataTroca() {
		return dataTroca;
	}

	public void setDataTroca(LocalDate dataTroca) {
		this.dataTroca = dataTroca;
	}

	public StatusTroca getStatusTroca() {
		return statusTroca;
	}

	public void setStatus_troca(StatusTroca statusTroca) {
		this.statusTroca = statusTroca;
	}
	
	
}
