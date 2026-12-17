package com.coffee.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coffee.backend.models.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

}
