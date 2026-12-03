package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import br.com.senaisp.bauru.projeto_integrador.models.Aluno;


@Repository
public class AlunoRepository {
	
	private Map<Integer, Aluno> banco = new HashMap<Integer, Aluno>();

	// Constructor
	public AlunoRepository() {
		//banco.put(1, new Aluno(1, 701, "Cliente 1", "cliente1", "cliente.1@gmail.com", "12345", "img/fotoPerfil.png", "TRUE"));
		//banco.put(2, new Aluno(2, 709, "Cliente 2", "cliente2", "cliente.2@gmail.com", "67890", "img/fotoPerfil.png", "TRUE"));
	}

	// Metodos
	public void salvar(Aluno aluno) {
	//	banco.put(aluno.getId(), aluno);
	}
}
