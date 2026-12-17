package com.coffee.backend.dto;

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
