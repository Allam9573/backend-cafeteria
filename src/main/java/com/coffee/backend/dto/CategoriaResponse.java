package com.coffee.backend.dto;

import java.util.List;

public class CategoriaResponse {

    private Long categoriaId;
    private String nombre;

    public CategoriaResponse(Long categoriaId, String nombre) {
        this.categoriaId = categoriaId;
        this.nombre = nombre;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public String getNombre() {
        return nombre;
    }

}
