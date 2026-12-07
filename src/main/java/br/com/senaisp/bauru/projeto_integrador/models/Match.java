package br.com.senaisp.bauru.projeto_integrador.models;

import java.time.LocalDate;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusMatch;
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
@Table(name = "matches")
public class Match {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_item_remetente", nullable = false)
    private Item itemR;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_item_destinatario", nullable = false)
	private Item itemD;
	
	@Enumerated(EnumType.STRING)
	@JdbcTypeCode(SqlTypes.VARCHAR)
	@Column(name = "status_match", nullable = false, length = 50)
    private StatusMatch statusMatch;
	
	@Column(name = "data_match", nullable = false)
	private LocalDate dataMatch;
	
	public Match() {}
    
    public Match(Item itemR, Item itemD, StatusMatch statusMatch, LocalDate dataMatch) {
    	this.itemR = itemR;
        this.itemD = itemD;
        this.statusMatch = statusMatch;
        this.dataMatch = dataMatch;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Item getItemR() {
		return itemR;
	}

	public void setItemR(Item itemR) {
		this.itemR = itemR;
	}

	public Item getItemD() {
		return itemD;
	}

	public void setItemD(Item itemD) {
		this.itemD = itemD;
	}

	public StatusMatch getStatusMatch() {
		return statusMatch;
	}

	public void setStatusMatch(StatusMatch statusMatch) {
		this.statusMatch = statusMatch;
	}

	public LocalDate getDataMatch() {
		return dataMatch;
	}

	public void setDataMatch(LocalDate dataMatch) {
		this.dataMatch = dataMatch;
	}
	
	
	
}
