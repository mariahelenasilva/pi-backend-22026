package br.com.senaisp.bauru.projeto_integrador.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.models.Aluno;
import br.com.senaisp.bauru.projeto_integrador.services.AlunoService;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
	
//	private AlunoService service;
//	
//	public AlunoController(AlunoService serv) {
//		service = serv;
//	}

//	@GetMapping("/{id}")
//	public Aluno buscar() {
//		return new Aluno(
//				1, 
//				"Maria Helena", 
//				"mariahelena", 
//				"maria.silva137@portalsesisp.org.br", 
//				"123456"
//			);
//	}
	
//    @GetMapping
//    public List<Aluno> listar() {
//
//        return List.of(
//                new Aluno(
//                		123, 
//        				"Livia Pereira", 
//        				"liviapereira", 
//        				"livia.pereira@portalsesisp.org.br", 
//        				"123456"
//                ),
//                new Aluno(
//                		456, 
//        				"Ana Clara Rodrigues", 
//        				"anaclararodrigues", 
//        				"ana.rodrigues@portalsesisp.org.br", 
//        				"123456"
//                )
//        );
//
//    }
    
//	@PostMapping
//	public ResponseEntity<Aluno> cadastrar(@RequestBody Aluno aluno) {
//
//	    service.salvar(aluno);
//
//	    return ResponseEntity.status(201).body(aluno);
//	}
}