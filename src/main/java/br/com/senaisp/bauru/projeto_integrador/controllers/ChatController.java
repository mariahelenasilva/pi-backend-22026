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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.security.SessaoAluno;
import br.com.senaisp.bauru.projeto_integrador.services.ChatService;
import br.com.senaisp.bauru.projeto_integrador.services.ChatService.Mensagem;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@RestController
@RequestMapping("/chats/{chatId}/mensagens")
public class ChatController {
    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    @GetMapping
    public List<Mensagem> listar(@AuthenticationPrincipal Jwt jwt, @PathVariable Long chatId) {
        return service.listar(SessaoAluno.id(jwt), chatId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mensagem enviar(@AuthenticationPrincipal Jwt jwt, @PathVariable Long chatId,
            @Valid @RequestBody Envio envio) {
        return service.enviar(SessaoAluno.id(jwt), chatId, envio.texto());
    }

    public record Envio(@NotBlank @Size(max = 255) String texto) {}
}
