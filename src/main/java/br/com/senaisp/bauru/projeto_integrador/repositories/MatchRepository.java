package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.senaisp.bauru.projeto_integrador.models.Match;
import jakarta.persistence.LockModeType;

public interface MatchRepository extends JpaRepository<Match, Long> {

    @EntityGraph(attributePaths = {"itemR.aluno", "itemD.aluno"})
    @Query("""
            select proposta from Match proposta
            where proposta.itemR.aluno.id = :alunoId or proposta.itemD.aluno.id = :alunoId
            order by proposta.id desc
            """)
    List<Match> findParticipatingByAlunoId(@Param("alunoId") Long alunoId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select proposta from Match proposta where proposta.id = :id")
    Optional<Match> findByIdForUpdate(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select proposta from Match proposta
            where proposta.id = (select conversa.match.id from Chat conversa where conversa.id = :chatId)
            """)
    Optional<Match> findByChatIdForUpdate(@Param("chatId") Long chatId);
}
