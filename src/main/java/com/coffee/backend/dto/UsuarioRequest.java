package com.coffee.backend.dto;

import lombok.Data;

@Data
public class UsuarioRequest {

    private String nombre;
    private String correo;
    private String telefono;
    private String contrasenia;

}
