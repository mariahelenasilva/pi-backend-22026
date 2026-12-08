package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.senaisp.bauru.projeto_integrador.models.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    Optional<Aluno> findByEmailIgnoreCase(String email);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(
        String email,
        Long id
    );    
}