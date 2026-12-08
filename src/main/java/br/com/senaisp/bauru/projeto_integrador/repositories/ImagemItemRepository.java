package br.com.senaisp.bauru.projeto_integrador.repositories;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.senaisp.bauru.projeto_integrador.models.ImagemItem;

public interface ImagemItemRepository extends JpaRepository<ImagemItem, Long> {

    List<ImagemItem> findByItemIdInOrderByOrdemAscIdAsc(Collection<Long> itemIds);
}
