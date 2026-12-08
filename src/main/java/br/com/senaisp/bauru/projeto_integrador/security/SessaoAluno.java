package br.com.senaisp.bauru.projeto_integrador.security;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.oauth2.jwt.Jwt;

public final class SessaoAluno {

    private SessaoAluno() {
    }

    public static Long id(Jwt jwt) {
        if (jwt == null) {
            throw new BadCredentialsException("Sessão inválida");
        }

        try {
            long id = Long.parseLong(jwt.getSubject());
            if (id > 0) {
                return id;
            }
        } catch (NumberFormatException ex) {
            throw new BadCredentialsException("Sessão inválida", ex);
        }

        throw new BadCredentialsException("Sessão inválida");
    }
}
