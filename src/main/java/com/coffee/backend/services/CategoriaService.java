package com.coffee.backend.services;

import java.util.List;

import com.coffee.backend.dto.CategoriaRequest;
import com.coffee.backend.dto.CategoriaResponse;

public interface CategoriaService {

    public CategoriaResponse crearCategoria(CategoriaRequest request);

    public List<CategoriaResponse> listarCategorias();

    public CategoriaResponse buscarCategoria(Long id);

    public CategoriaResponse editarCategoria(Long id, CategoriaRequest request);

    public boolean eliminarCategoria(Long id);
    
}
