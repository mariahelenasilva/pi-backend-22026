package br.com.senaisp.bauru.projeto_integrador.controllers;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.senaisp.bauru.projeto_integrador.dtos.AuthDtos.Login;
import br.com.senaisp.bauru.projeto_integrador.dtos.AuthDtos.Token;
import br.com.senaisp.bauru.projeto_integrador.services.AuthService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService auth;

    public AuthController(AuthService auth) {
        this.auth = auth;
    }

    @PostMapping("/login")
    public ResponseEntity<Token> login(@Valid @RequestBody Login dados) {
        return ResponseEntity.ok().cacheControl(CacheControl.noStore()).body(auth.entrar(dados));
    }
}
