package br.com.senaisp.bauru.projeto_integrador.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.dtos.AlunoDtos.Atualizacao;
import br.com.senaisp.bauru.projeto_integrador.dtos.AlunoDtos.Cadastro;
import br.com.senaisp.bauru.projeto_integrador.dtos.AlunoDtos.Resposta;
import br.com.senaisp.bauru.projeto_integrador.security.SessaoAluno;
import br.com.senaisp.bauru.projeto_integrador.services.AlunoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunos;

    public AlunoController(AlunoService alunos) {
        this.alunos = alunos;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Resposta cadastrar(@Valid @RequestBody Cadastro dados) {
        return alunos.cadastrar(dados);
    }

    @GetMapping("/me")
    public Resposta perfil(@AuthenticationPrincipal Jwt jwt) {
        return alunos.perfil(SessaoAluno.id(jwt));
    }

    @PatchMapping("/me")
    public Resposta atualizar(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody Atualizacao dados) {
        return alunos.atualizar(SessaoAluno.id(jwt), dados);
    }
}
