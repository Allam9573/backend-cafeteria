package com.coffee.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coffee.backend.models.Usuario;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByActivoTrue();
}
