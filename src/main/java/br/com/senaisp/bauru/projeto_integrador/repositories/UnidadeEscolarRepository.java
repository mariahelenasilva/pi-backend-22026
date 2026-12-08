package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senaisp.bauru.projeto_integrador.models.UnidadeEscolar;

public interface UnidadeEscolarRepository extends JpaRepository<UnidadeEscolar, Long> {

    List<UnidadeEscolar> findAllByAtivaTrueOrderByNomeUnidadeAsc();

    Optional<UnidadeEscolar> findByIdAndAtivaTrue(Long id);
}
