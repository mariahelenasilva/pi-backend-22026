package br.com.senaisp.bauru.projeto_integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.senaisp.bauru.projeto_integrador.models.Categoria;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria,Long> {}
