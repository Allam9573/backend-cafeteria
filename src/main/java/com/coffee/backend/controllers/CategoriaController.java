package com.coffee.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coffee.backend.dto.CategoriaRequest;
import com.coffee.backend.dto.CategoriaResponse;
import com.coffee.backend.services.CategoriaService;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<CategoriaResponse> listarCategorias() {
        return this.categoriaService.listarCategorias();
    }

    @PostMapping
    public CategoriaResponse crearCategoria(@RequestBody CategoriaRequest request) {
        return this.categoriaService.crearCategoria(request);
    }

}
