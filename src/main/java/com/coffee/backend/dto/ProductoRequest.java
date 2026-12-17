package com.coffee.backend.dto;

import lombok.Data;

@Data
public class ProductoRequest {

    private String nombre;
    private String descripcion;
    private int stock;
    private double precio;
    private Long categoriaId;

}
