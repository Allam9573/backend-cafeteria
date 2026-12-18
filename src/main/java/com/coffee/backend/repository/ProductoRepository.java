package com.coffee.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coffee.backend.models.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    public List<Producto> findByActivoTrue();

    public List<Producto> findByCategoriaCategoriaId(Long id);
}
