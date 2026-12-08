package br.com.senaisp.bauru.projeto_integrador.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.com.senaisp.bauru.projeto_integrador.exceptions.RecursoNaoEncontradoException;
import br.com.senaisp.bauru.projeto_integrador.models.Aluno;
import br.com.senaisp.bauru.projeto_integrador.models.Chat;
import br.com.senaisp.bauru.projeto_integrador.models.Match;
import br.com.senaisp.bauru.projeto_integrador.models.Mensagens;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusMatch;
import br.com.senaisp.bauru.projeto_integrador.repositories.ChatRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.MatchRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.MensagensRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.TrocaRepository;

@Service
public class ChatService {
    private final ChatRepository chats;
    private final MatchRepository propostas;
    private final TrocaRepository trocas;
    private final MensagensRepository mensagens;
    private final AlunoService alunos;

    public ChatService(ChatRepository chats, MatchRepository propostas, TrocaRepository trocas,
            MensagensRepository mensagens, AlunoService alunos) {
        this.chats = chats;
        this.propostas = propostas;
        this.trocas = trocas;
        this.mensagens = mensagens;
        this.alunos = alunos;
    }

    @Transactional(readOnly = true)
    public List<Mensagem> listar(Long alunoId, Long chatId) {
        alunos.alunoAtivo(alunoId);
        validarParticipacao(buscarChat(chatId).getMatch(), alunoId);
        return mensagens.findAllByChatIdOrderByIdAsc(chatId).stream().map(ChatService::resposta).toList();
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Mensagem enviar(Long alunoId, Long chatId, String texto) {
        Aluno aluno = alunos.alunoAtivo(alunoId);
        Match proposta = propostas.findByChatIdForUpdate(chatId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Conversa não encontrada"));
        validarParticipacao(proposta, alunoId);
        if (proposta.getStatusMatch() == StatusMatch.REJEITADO || trocas.existsByMatchId(proposta.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A conversa está encerrada");
        }
        Chat chat = chats.getReferenceById(chatId);
        return resposta(mensagens.save(new Mensagens(chat, aluno, texto.strip(), LocalDate.now())));
    }

    private Chat buscarChat(Long chatId) {
        return chats.findById(chatId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Conversa não encontrada"));
    }

    private void validarParticipacao(Match proposta, Long alunoId) {
        if (!TrocaService.participa(proposta, alunoId)) {
            throw new RecursoNaoEncontradoException("Conversa não encontrada");
        }
    }

    private static Mensagem resposta(Mensagens mensagem) {
        Aluno aluno = mensagem.getAluno();
        return new Mensagem(mensagem.getId(), aluno.getId(), aluno.getNome(), mensagem.getTexto(),
                mensagem.getDataMensagem());
    }

    public record Mensagem(Long id, Long alunoId, String alunoNome, String texto, LocalDate data) {}
}
