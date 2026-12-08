package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senaisp.bauru.projeto_integrador.models.Mensagens;

public interface MensagensRepository extends JpaRepository<Mensagens, Long> {

    @EntityGraph(attributePaths = "aluno")
    List<Mensagens> findAllByChatIdOrderByIdAsc(Long chatId);
}
