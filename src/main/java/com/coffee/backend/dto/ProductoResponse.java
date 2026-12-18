package com.coffee.backend.dto;

public class ProductoResponse {

    private Long productoId;
    private String nombre;
    private String descripcion;
    private int stock;
    private double precio;
    private Long categoriaId;
    private String nombreCategoria;

    public ProductoResponse(Long productoId, String nombre, String descripcion, int stock, double precio,
            Long categoriaId, String nombreCategoria) {
        this.productoId = productoId;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precio = precio;
        this.categoriaId = categoriaId;
        this.nombreCategoria = nombreCategoria;
    }

    public Long getProductoId() {
        return productoId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

}
