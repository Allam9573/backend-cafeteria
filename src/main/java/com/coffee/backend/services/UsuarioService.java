package com.coffee.backend.services;

import java.util.List;

import com.coffee.backend.dto.CoffeePointRequest;
import com.coffee.backend.dto.UsuarioRequest;
import com.coffee.backend.dto.UsuarioResponse;

public interface UsuarioService {

    public UsuarioResponse crearUsuario(UsuarioRequest request);

    public List<UsuarioResponse> listarUsuarios();

    public UsuarioResponse actualizarUsuario(Long id, UsuarioRequest request);

    public UsuarioResponse buscarUsuario(Long id);

    public UsuarioResponse actualizarCoffeePoints(Long id, CoffeePointRequest request);

    public boolean eliminarUsuario(Long id);

    public UsuarioResponse restaurarUsuario(Long id);

}
