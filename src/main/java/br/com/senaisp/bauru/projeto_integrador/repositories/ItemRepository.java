package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.senaisp.bauru.projeto_integrador.models.Item;
import br.com.senaisp.bauru.projeto_integrador.models.enums.StatusItem;
import jakarta.persistence.LockModeType;

public interface ItemRepository extends JpaRepository<Item, Long> {

    @Query("""
        select item from Item item
        join fetch item.aluno aluno
        join fetch item.categoria categoria
        where item.statusItem = :status
          and aluno.ativo = true
          and categoria.ativa = true
          and (:categoriaId is null or categoria.id = :categoriaId)
          and (:busca = ''
            or lower(item.nome) like :busca escape '!'
            or lower(item.descricao) like :busca escape '!'
            or lower(aluno.nome) like :busca escape '!'
            or lower(categoria.categoria) like :busca escape '!')
        order by item.dataCadastro desc, item.id desc
        """)
    List<Item> buscarCatalogo(
        @Param("busca") String busca,
        @Param("categoriaId") Long categoriaId,
        @Param("status") StatusItem status
    );

    @EntityGraph(attributePaths = {"categoria", "aluno"})
    List<Item> findByAluno_IdAndStatusItemNotOrderByDataCadastroDescIdDesc(Long alunoId, StatusItem status);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select item from Item item where item.id = :id")
    Optional<Item> findByIdForUpdate(@Param("id") Long id);
}
