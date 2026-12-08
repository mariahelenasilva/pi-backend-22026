package br.com.senaisp.bauru.projeto_integrador.services;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.senaisp.bauru.projeto_integrador.dtos.AuthDtos.Login;
import br.com.senaisp.bauru.projeto_integrador.dtos.AuthDtos.Token;
import br.com.senaisp.bauru.projeto_integrador.models.Aluno;
import br.com.senaisp.bauru.projeto_integrador.repositories.AlunoRepository;

@Service
public class AuthService {

    private static final long EXPIRACAO_EM_SEGUNDOS = 3600;

    private final AlunoRepository alunos;
    private final PasswordEncoder senhas;
    private final JwtEncoder jwt;
    private final String emissor;
    private final String hashAlternativo;

    public AuthService(AlunoRepository alunos, PasswordEncoder senhas, JwtEncoder jwt,
        @Value("${app.jwt.issuer}") String emissor) {
        this.alunos = alunos;
        this.senhas = senhas;
        this.jwt = jwt;
        this.emissor = emissor;
        this.hashAlternativo = senhas.encode(UUID.randomUUID().toString());
    }

    @Transactional(readOnly = true)
    public Token entrar(Login dados) {
        if (dados.senha().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new BadCredentialsException("Credenciais inválidas");
        }

        Aluno aluno = alunos.findByEmailIgnoreCase(dados.email().strip()).orElse(null);
        String hash = aluno == null ? hashAlternativo : aluno.getSenha();
        if (!senhas.matches(dados.senha(), hash) || aluno == null || !Boolean.TRUE.equals(aluno.getAtivo())) {
            throw new BadCredentialsException("Credenciais inválidas");
        }

        Instant agora = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
            .issuer(emissor)
            .subject(aluno.getId().toString())
            .issuedAt(agora)
            .expiresAt(agora.plusSeconds(EXPIRACAO_EM_SEGUNDOS))
            .claim("perfil", List.of("ALUNO"))
            .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwt.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new Token(token, "Bearer", EXPIRACAO_EM_SEGUNDOS);
    }
}
