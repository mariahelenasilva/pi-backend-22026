package br.com.senaisp.bauru.projeto_integrador.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.security.SessaoAluno;
import br.com.senaisp.bauru.projeto_integrador.services.TrocaService;
import br.com.senaisp.bauru.projeto_integrador.services.TrocaService.Resumo;
import br.com.senaisp.bauru.projeto_integrador.services.TrocaService.Situacao;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/trocas")
public class TrocaController {
    private final TrocaService service;

    public TrocaController(TrocaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Resumo> listar(@AuthenticationPrincipal Jwt jwt) {
        return service.listar(SessaoAluno.id(jwt));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resumo propor(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody Proposta proposta) {
        return service.propor(SessaoAluno.id(jwt), proposta.itemRemetenteId(), proposta.itemDestinatarioId());
    }

    @PatchMapping("/{id}/status")
    public Resumo atualizarStatus(@AuthenticationPrincipal Jwt jwt, @PathVariable Long id,
            @Valid @RequestBody Atualizacao atualizacao) {
        return service.atualizarStatus(SessaoAluno.id(jwt), id, atualizacao.status());
    }

    public record Proposta(@NotNull @Positive Long itemRemetenteId, @NotNull @Positive Long itemDestinatarioId) {}

    public record Atualizacao(@NotNull Situacao status) {}
}
