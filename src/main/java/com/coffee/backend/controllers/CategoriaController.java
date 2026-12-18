package com.coffee.backend.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coffee.backend.dto.CategoriaRequest;
import com.coffee.backend.dto.CategoriaResponse;
import com.coffee.backend.dto.ProductoResponse;
import com.coffee.backend.services.CategoriaService;
import com.coffee.backend.services.ProductoService;

@RestController
@RequestMapping("/api/v1/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final ProductoService productoService;

    public CategoriaController(CategoriaService categoriaService, ProductoService productoService) {
        this.categoriaService = categoriaService;
        this.productoService = productoService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> crearCategoria(@RequestBody CategoriaRequest request) {
        CategoriaResponse response = this.categoriaService.crearCategoria(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listarCategorias() {
        List<CategoriaResponse> response = this.categoriaService.listarCategorias();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> actualizarCategoria(@PathVariable Long categoriaId,
            @RequestBody CategoriaRequest request) {
        CategoriaResponse response = this.categoriaService.editarCategoria(categoriaId, request);
        if (response != null) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCategoria(@PathVariable Long categoriaId) {
        boolean response = this.categoriaService.eliminarCategoria(categoriaId);
        if (!response) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.noContent().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponse> buscarCategoria(@PathVariable Long categoriaId) {
        CategoriaResponse response = this.categoriaService.buscarCategoria(categoriaId);
        if (response != null) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @GetMapping("/{categoriaId}/productos")
    public ResponseEntity<List<ProductoResponse>> listarProductosPorCategoria(@PathVariable Long categoriaId) {
        List<ProductoResponse> response = this.productoService.listarProductosPorCategoria(categoriaId);
        return ResponseEntity.ok(response);
    }
}
