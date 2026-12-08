package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senaisp.bauru.projeto_integrador.models.Troca;

public interface TrocaRepository extends JpaRepository<Troca, Long> {
    List<Troca> findAllByMatchIdIn(Collection<Long> matchIds);

    Optional<Troca> findByMatchId(Long matchId);

    boolean existsByMatchId(Long matchId);
}
