package br.com.senaisp.bauru.projeto_integrador.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.dtos.UnidadeEscolarResposta;
import br.com.senaisp.bauru.projeto_integrador.services.UnidadeEscolarService;

@RestController
@RequestMapping("/unidades-escolares")
public class UnidadeEscolarController {

    private final UnidadeEscolarService unidades;

    public UnidadeEscolarController(UnidadeEscolarService unidades) {
        this.unidades = unidades;
    }

    @GetMapping
    public List<UnidadeEscolarResposta> listar() {
        return unidades.listar();
    }
}
