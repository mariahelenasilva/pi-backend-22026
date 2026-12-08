package br.com.senaisp.bauru.projeto_integrador.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.dtos.ItemDtos.Cadastro;
import br.com.senaisp.bauru.projeto_integrador.dtos.ItemDtos.Resposta;
import br.com.senaisp.bauru.projeto_integrador.security.SessaoAluno;
import br.com.senaisp.bauru.projeto_integrador.services.ItemService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/itens")
public class ItemController {

    private final ItemService itens;

    public ItemController(ItemService itens) {
        this.itens = itens;
    }

    @GetMapping
    public List<Resposta> catalogo(
        @RequestParam(required = false) String busca,
        @RequestParam(required = false) Long categoriaId
    ) {
        return itens.catalogo(busca, categoriaId);
    }

    @GetMapping("/{id}")
    public Resposta buscar(@PathVariable Long id) {
        return itens.buscar(id);
    }

    @GetMapping("/me")
    public List<Resposta> meusItens(@AuthenticationPrincipal Jwt jwt) {
        return itens.meusItens(SessaoAluno.id(jwt));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resposta cadastrar(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody Cadastro dados) {
        return itens.cadastrar(SessaoAluno.id(jwt), dados);
    }
}
