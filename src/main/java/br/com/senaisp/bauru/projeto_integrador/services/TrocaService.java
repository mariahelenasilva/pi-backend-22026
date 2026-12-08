package br.com.senaisp.bauru.projeto_integrador.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import br.com.senaisp.bauru.projeto_integrador.exceptions.RecursoNaoEncontradoException;
import br.com.senaisp.bauru.projeto_integrador.models.Aluno;
import br.com.senaisp.bauru.projeto_integrador.models.Chat;
import br.com.senaisp.bauru.projeto_integrador.models.Item;
import br.com.senaisp.bauru.projeto_integrador.models.Match;
import br.com.senaisp.bauru.projeto_integrador.models.Troca;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusItem;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusMatch;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusTroca;
import br.com.senaisp.bauru.projeto_integrador.repositories.ChatRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.ItemRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.MatchRepository;
import br.com.senaisp.bauru.projeto_integrador.repositories.TrocaRepository;

@Service
public class TrocaService {
    private final MatchRepository propostas;
    private final ItemRepository itens;
    private final ChatRepository chats;
    private final TrocaRepository trocas;
    private final AlunoService alunos;

    public TrocaService(MatchRepository propostas, ItemRepository itens, ChatRepository chats,
            TrocaRepository trocas, AlunoService alunos) {
        this.propostas = propostas;
        this.itens = itens;
        this.chats = chats;
        this.trocas = trocas;
        this.alunos = alunos;
    }

    @Transactional(readOnly = true)
    public List<Resumo> listar(Long alunoId) {
        alunos.alunoAtivo(alunoId);
        List<Match> associadas = propostas.findParticipatingByAlunoId(alunoId);
        if (associadas.isEmpty()) {
            return List.of();
        }

        List<Long> ids = associadas.stream().map(Match::getId).toList();
        Map<Long, Long> chatsPorProposta = chats.findAllByMatchIdIn(ids).stream()
                .collect(Collectors.toMap(chat -> chat.getMatch().getId(), Chat::getId));
        Map<Long, StatusTroca> encerramentos = trocas.findAllByMatchIdIn(ids).stream()
                .collect(Collectors.toMap(troca -> troca.getMatch().getId(), Troca::getStatusTroca));

        return associadas.stream()
                .map(proposta -> resumo(proposta, chatsPorProposta.get(proposta.getId()),
                        situacao(proposta, encerramentos.get(proposta.getId()))))
                .toList();
    }

    @Transactional
    public Resumo propor(Long alunoId, Long itemRemetenteId, Long itemDestinatarioId) {
        alunos.alunoAtivo(alunoId);
        if (itemRemetenteId.equals(itemDestinatarioId)) {
            throw new IllegalArgumentException("Selecione dois itens diferentes");
        }

        ParItens par = buscarItensParaAtualizar(itemRemetenteId, itemDestinatarioId);
        if (!par.remetente().getAluno().getId().equals(alunoId)) {
            throw new RecursoNaoEncontradoException("Seu item não foi encontrado");
        }
        Aluno destinatario = par.destinatario().getAluno();
        if (destinatario.getId().equals(alunoId)) {
            throw new IllegalArgumentException("Escolha um item anunciado por outro estudante");
        }
        if (!Boolean.TRUE.equals(destinatario.getAtivo())) {
            throw new RecursoNaoEncontradoException("O item de destino não está disponível");
        }

        atualizarItens(par, StatusItem.DISPONIVEL, StatusItem.EM_MATCH);
        Match proposta = propostas.save(new Match(par.remetente(), par.destinatario(), StatusMatch.PENDENTE,
                LocalDate.now()));
        Chat chat = chats.save(new Chat(proposta));
        return resumo(proposta, chat.getId(), Situacao.PENDENTE);
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public Resumo atualizarStatus(Long alunoId, Long propostaId, Situacao nova) {
        alunos.alunoAtivo(alunoId);
        Match proposta = propostas.findByIdForUpdate(propostaId)
                .filter(registro -> participa(registro, alunoId))
                .orElseThrow(() -> new RecursoNaoEncontradoException("Troca não encontrada"));
        StatusTroca encerramento = trocas.findByMatchId(propostaId).map(Troca::getStatusTroca).orElse(null);
        Situacao atual = situacao(proposta, encerramento);
        Long chatId = chats.findByMatchId(propostaId).map(Chat::getId).orElse(null);
        if ((nova == Situacao.ACEITO || nova == Situacao.REJEITADO)
                && !proposta.getItemD().getAluno().getId().equals(alunoId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Apenas o destinatário pode responder à proposta");
        }
        if (atual == nova) {
            return resumo(proposta, chatId, atual);
        }
        if (atual != Situacao.PENDENTE && atual != Situacao.ACEITO) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A troca já foi encerrada");
        }

        switch (nova) {
            case ACEITO, REJEITADO -> receberResposta(proposta, atual, nova);
            case CONCLUIDA -> {
                if (atual != Situacao.ACEITO) {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Aceite a proposta antes de concluir");
                }
                encerrar(proposta, StatusTroca.CONCLUIDA, StatusItem.TROCADO);
            }
            case CANCELADA -> encerrar(proposta, StatusTroca.CANCELADA, StatusItem.DISPONIVEL);
            case PENDENTE -> throw new ResponseStatusException(HttpStatus.CONFLICT, "A proposta já foi respondida");
        }
        return resumo(proposta, chatId, nova);
    }

    private void receberResposta(Match proposta, Situacao atual, Situacao nova) {
        if (atual != Situacao.PENDENTE) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "A proposta já foi respondida");
        }
        if (nova == Situacao.REJEITADO) {
            atualizarItens(buscarItensDaPropostaParaAtualizar(proposta), StatusItem.EM_MATCH, StatusItem.DISPONIVEL);
            proposta.setStatusMatch(StatusMatch.REJEITADO);
        } else {
            proposta.setStatusMatch(StatusMatch.ACEITO);
        }
    }

    private void encerrar(Match proposta, StatusTroca status, StatusItem novoStatusItens) {
        atualizarItens(buscarItensDaPropostaParaAtualizar(proposta), StatusItem.EM_MATCH, novoStatusItens);
        trocas.save(new Troca(proposta, LocalDate.now(), status));
    }

    private ParItens buscarItensDaPropostaParaAtualizar(Match proposta) {
        return buscarItensParaAtualizar(proposta.getItemR().getId(), proposta.getItemD().getId());
    }

    private ParItens buscarItensParaAtualizar(Long remetenteId, Long destinatarioId) {
        // A mesma ordem de bloqueio evita ciclos entre propostas sobre o mesmo par de itens.
        boolean remetentePrimeiro = remetenteId < destinatarioId;
        Item primeiro = buscarItemParaAtualizar(remetentePrimeiro ? remetenteId : destinatarioId);
        Item segundo = buscarItemParaAtualizar(remetentePrimeiro ? destinatarioId : remetenteId);
        return remetentePrimeiro ? new ParItens(primeiro, segundo) : new ParItens(segundo, primeiro);
    }

    private Item buscarItemParaAtualizar(Long id) {
        return itens.findByIdForUpdate(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item não encontrado"));
    }

    private void atualizarItens(ParItens par, StatusItem esperado, StatusItem novo) {
        if (par.remetente().getStatus_item() != esperado || par.destinatario().getStatus_item() != esperado) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "O estado dos itens não permite a operação");
        }
        par.remetente().setStatus_item(novo);
        par.destinatario().setStatus_item(novo);
    }

    static boolean participa(Match proposta, Long alunoId) {
        return proposta.getItemR().getAluno().getId().equals(alunoId)
                || proposta.getItemD().getAluno().getId().equals(alunoId);
    }

    private static Situacao situacao(Match proposta, StatusTroca encerramento) {
        if (encerramento != null) {
            return switch (encerramento) {
                case CONCLUIDA -> Situacao.CONCLUIDA;
                case CANCELADA -> Situacao.CANCELADA;
            };
        }
        return switch (proposta.getStatusMatch()) {
            case PENDENTE -> Situacao.PENDENTE;
            case ACEITO -> Situacao.ACEITO;
            case REJEITADO -> Situacao.REJEITADO;
        };
    }

    private static Resumo resumo(Match proposta, Long chatId, Situacao situacao) {
        Item oferta = proposta.getItemR();
        Item destino = proposta.getItemD();
        Aluno remetente = oferta.getAluno();
        Aluno destinatario = destino.getAluno();
        return new Resumo(proposta.getId(), chatId, oferta.getId(), oferta.getNome(), destino.getId(), destino.getNome(),
                remetente.getId(), remetente.getNome(), destinatario.getId(), destinatario.getNome(), situacao,
                proposta.getDataMatch());
    }

    private record ParItens(Item remetente, Item destinatario) {}

    public enum Situacao {
        PENDENTE,
        ACEITO,
        REJEITADO,
        CONCLUIDA,
        CANCELADA
    }

    public record Resumo(Long id, Long chatId, Long itemRemetenteId, String itemRemetenteNome,
            Long itemDestinatarioId, String itemDestinatarioNome, Long remetenteId, String remetenteNome,
            Long destinatarioId, String destinatarioNome, Situacao status, LocalDate data) {}
}
