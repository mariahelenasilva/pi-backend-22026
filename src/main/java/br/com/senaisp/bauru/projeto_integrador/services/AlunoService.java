package br.com.senaisp.bauru.projeto_integrador.services;

import java.nio.charset.StandardCharsets;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Locale;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.com.senaisp.bauru.projeto_integrador.dtos.AlunoDtos.Atualizacao;
import br.com.senaisp.bauru.projeto_integrador.dtos.AlunoDtos.Cadastro;
import br.com.senaisp.bauru.projeto_integrador.dtos.AlunoDtos.Resposta;
import br.com.senaisp.bauru.projeto_integrador.models.Aluno;
import br.com.senaisp.bauru.projeto_integrador.models.UnidadeEscolar;
import br.com.senaisp.bauru.projeto_integrador.repositories.AlunoRepository;

@Service
public class AlunoService {

    private final AlunoRepository alunos;
    private final UnidadeEscolarService unidades;
    private final PasswordEncoder senhas;
    private final ArmazenamentoImagem imagens;

    public AlunoService(AlunoRepository alunos, UnidadeEscolarService unidades, PasswordEncoder senhas,
        ArmazenamentoImagem imagens) {
        this.alunos = alunos;
        this.unidades = unidades;
        this.senhas = senhas;
        this.imagens = imagens;
    }

    @Transactional
    public Resposta cadastrar(Cadastro dados) {
        String email = dados.email().strip().toLowerCase(Locale.ROOT);
        if (alunos.existsByEmail(email)) {
            throw emailCadastrado();
        }
        if (dados.senha().getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new IllegalArgumentException("A senha deve ter até 72 bytes");
        }

        UnidadeEscolar unidade = unidades.buscarAtiva(dados.unidadeId());
        String senhaHash = senhas.encode(dados.senha());
        String urlFoto = dados.urlFoto();
        if (urlFoto != null && urlFoto.isBlank()) {
            urlFoto = null;
        }

        Aluno aluno = new Aluno(null, unidade, dados.nome().strip(), dados.usuario().strip(),
            email, senhaHash, urlFoto, true);
        try {
            return resposta(alunos.saveAndFlush(aluno));
        } catch (DataIntegrityViolationException ex) {
            if (ex.getMostSpecificCause() instanceof SQLIntegrityConstraintViolationException sql
                && sql.getErrorCode() == 1062) {
                throw emailCadastrado();
            }
            throw ex;
        }
    }

    @Transactional(readOnly = true)
    public Resposta perfil(Long id) {
        return resposta(alunoAtivo(id));
    }

    @Transactional
    public Resposta atualizar(Long id, Atualizacao dados) {
        Aluno aluno = alunoAtivo(id);
        if (dados.nome() != null) {
            aluno.setNome(dados.nome().strip());
        }
        if (dados.urlFoto() != null) {
            imagens.validarReferencia(dados.urlFoto(), id);
            aluno.setUrlFoto_perfil(dados.urlFoto().isBlank() ? null : dados.urlFoto());
        }
        return resposta(aluno);
    }

    public Aluno alunoAtivo(Long id) {
        return alunos.findById(id)
            .filter(aluno -> Boolean.TRUE.equals(aluno.getAtivo()))
            .orElseThrow(() -> new BadCredentialsException("Sessão inválida"));
    }

    private Resposta resposta(Aluno aluno) {
        UnidadeEscolar unidade = aluno.getUnidadeEscolar();
        return new Resposta(aluno.getId(), aluno.getNome(), aluno.getUsuario(), aluno.getEmail(),
            unidade.getId(), unidade.getNomeUnidade(), aluno.getUrlFoto());
    }

    private ResponseStatusException emailCadastrado() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "E-mail já cadastrado");
    }
}
