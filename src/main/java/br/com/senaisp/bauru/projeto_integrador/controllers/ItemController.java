package br.com.senaisp.bauru.projeto_integrador.controllers;

import java.time.LocalDate;
import java.time.Month;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.models.Item;

@RestController
public class ItemController {

	//@GetMapping("/getItem")
//	public Item getItem() {
//		return new Item(1, "Box de Livros", "Box de 3 Livros sobre Programação Orientada a Objetos", 
//				"Disponível", LocalDate.of(2026, Month.OCTOBER, 05).atStartOfDay(), "Novo");
//	}
}
