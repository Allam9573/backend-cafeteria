package com.coffee.backend.dto;

public class UsuarioResponse {

    private Long usuarioId;
    private String nombre;
    private String correo;
    private String telefono;
    private int coffeePoints;

    public UsuarioResponse(Long usuarioId, String nombre, String correo, String telefono, int coffeePoints) {
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.coffeePoints = coffeePoints;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public int getCoffeePoints() {
        return coffeePoints;
    }

}
