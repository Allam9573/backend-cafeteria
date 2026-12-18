package com.coffee.backend.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.coffee.backend.dto.CategoriaRequest;
import com.coffee.backend.dto.CategoriaResponse;
import com.coffee.backend.dto.ProductoResponse;
import com.coffee.backend.models.Categoria;
import com.coffee.backend.repository.CategoriaRepository;
import com.coffee.backend.repository.ProductoRepository;
import com.coffee.backend.services.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository, ProductoRepository productoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public CategoriaResponse crearCategoria(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNombre(request.getNombre());
        Categoria categoriaGuardada = this.categoriaRepository.save(categoria);
        return convertToResponse(categoriaGuardada);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoriaResponse> listarCategorias() {
        return this.categoriaRepository.findAll().stream().map(this::convertToResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoriaResponse buscarCategoria(Long id) {
        return this.categoriaRepository.findById(id).map(this::convertToResponse).orElse(null);
    }

    @Override
    @Transactional
    public CategoriaResponse editarCategoria(Long id, CategoriaRequest request) {
        Categoria categoria = this.categoriaRepository.findById(id).orElse(null);
        if (categoria != null) {
            categoria.setNombre(request.getNombre());
            Categoria categoriaEditada = this.categoriaRepository.save(categoria);
            return convertToResponse(categoriaEditada);
        }
        return null;
    }

    @Override
    @Transactional
    public boolean eliminarCategoria(Long id) {
        Categoria categoria = this.categoriaRepository.findById(id).orElse(null);
        if (categoria != null) {
            categoria.setActiva(false);
            this.categoriaRepository.save(categoria);
            return true;
        }
        return false;
    }


    private CategoriaResponse convertToResponse(Categoria categoria) {
        return new CategoriaResponse(categoria.getCategoriaId(), categoria.getNombre());
    }

}
