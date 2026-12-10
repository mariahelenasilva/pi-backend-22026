package br.com.senaisp.bauru.projeto_integrador.controllers;

import java.io.IOException;

import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.com.senaisp.bauru.projeto_integrador.security.SessaoAluno;
import br.com.senaisp.bauru.projeto_integrador.services.AlunoService;
import br.com.senaisp.bauru.projeto_integrador.services.ArmazenamentoImagem;

@RestController
@RequestMapping("/imagens")
public class ImagemController {
    private final ArmazenamentoImagem imagens;
    private final AlunoService alunos;

    public ImagemController(ArmazenamentoImagem imagens, AlunoService alunos) {
        this.imagens = imagens;
        this.alunos = alunos;
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.ACCEPTED)
    public Envio enviar(@AuthenticationPrincipal Jwt jwt, @RequestParam("foto") MultipartFile foto) throws IOException {
        long aluno = SessaoAluno.id(jwt);
        alunos.alunoAtivo(aluno);
        String arquivo = imagens.enviar(aluno, foto);
        return new Envio(arquivo, ArmazenamentoImagem.CAMINHO + arquivo);
    }

    @GetMapping("/{arquivo}/status")
    public Estado status(@AuthenticationPrincipal Jwt jwt, @PathVariable String arquivo) {
        return new Estado(imagens.pronta(arquivo, SessaoAluno.id(jwt)));
    }

    @GetMapping("/{arquivo}")
    public ResponseEntity<Void> mostrar(@PathVariable String arquivo) {
        return ResponseEntity.status(HttpStatus.FOUND)
            .location(imagens.endereco(arquivo))
            .cacheControl(CacheControl.noStore())
            .build();
    }

    public record Envio(String arquivo, String url) {}
    public record Estado(boolean pronta) {}
}
