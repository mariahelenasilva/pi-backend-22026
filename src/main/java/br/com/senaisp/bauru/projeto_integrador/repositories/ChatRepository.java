package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senaisp.bauru.projeto_integrador.models.Chat;

public interface ChatRepository extends JpaRepository<Chat, Long> {
    List<Chat> findAllByMatchIdIn(Collection<Long> matchIds);

    Optional<Chat> findByMatchId(Long matchId);
}
