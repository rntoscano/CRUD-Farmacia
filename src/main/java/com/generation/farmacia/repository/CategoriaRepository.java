package com.generation.farmacia.repository;

import com.farmacia.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    List<Categoria> findAllByTipoContainingIgnoreCase(String tipo);

    List<Categoria> findAllByDescricaoContainingIgnoreCase(String descricao);
}