package br.com.senaisp.bauru.projeto_integrador.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class AuthDtos {

    private AuthDtos() {
    }

    public record Login(
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Size(max = 72) String senha
    ) {
    }

    public record Token(String token, String tipo, long expiraEmSegundos) {
    }
}
