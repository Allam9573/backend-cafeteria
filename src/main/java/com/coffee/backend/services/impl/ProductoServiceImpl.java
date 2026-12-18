package com.coffee.backend.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coffee.backend.dto.ProductoRequest;
import com.coffee.backend.dto.ProductoResponse;
import com.coffee.backend.models.Categoria;
import com.coffee.backend.models.Producto;
import com.coffee.backend.repository.CategoriaRepository;
import com.coffee.backend.repository.ProductoRepository;
import com.coffee.backend.services.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public ProductoResponse crearProducto(ProductoRequest request) {
        Categoria categoria = this.categoriaRepository.findById(request.getCategoriaId()).orElse(null);
        if (categoria != null) {
            Producto producto = new Producto();
            producto.setNombre(request.getNombre());
            producto.setDescripcion(request.getDescripcion());
            producto.setPrecio(request.getPrecio());
            producto.setStock(request.getStock());
            producto.setCategoria(categoria);
            producto.setActivo(true);
            Producto productoSaved = this.productoRepository.save(producto);
            return convertResponse(productoSaved);
        } else {
            return null;
        }
    }

    @Override
    public List<ProductoResponse> listarProductos() {
        return this.productoRepository.findAll().stream().map(this::convertResponse).toList();
    }

    @Override
    public boolean eliminarProducto(Long id) {
        Producto producto = this.productoRepository.findById(id).orElse(null);
        if (producto != null) {
            producto.setActivo(false);
            this.productoRepository.save(producto);
            return true;

        } else {
            return false;
        }
    }

    @Override
    public ProductoResponse actualizarProducto(Long id, ProductoRequest request) {
        Producto producto = this.productoRepository.findById(id).orElse(null);
        Categoria categoria = this.categoriaRepository.findById(request.getCategoriaId()).orElse(null);
        if (categoria == null || producto == null) {
            return null;
        } else {
            producto.setNombre(request.getNombre());
            producto.setDescripcion(request.getDescripcion());
            producto.setPrecio(request.getPrecio());
            producto.setStock(request.getStock());
            producto.setCategoria(categoria);
            Producto productoActualizado = this.productoRepository.save(producto);
            return convertResponse(productoActualizado);
        }
    }

    @Override
    public boolean restaurarProducto(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'restaurarProducto'");
    }

    @Override
    public ProductoResponse buscarProducto(Long id) {
        return this.productoRepository.findById(id).map(this::convertResponse).orElse(null);

    }

    @Override
    public List<ProductoResponse> listarProductosPorCategoria(Long id) {
        return this.productoRepository.findByCategoriaCategoriaId(id).stream().map(this::convertResponse).toList();
    }

    private ProductoResponse convertResponse(Producto producto) {
        return new ProductoResponse(
                producto.getProductoId(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getStock(),
                producto.getPrecio(),
                producto.getCategoria().getCategoriaId(),
                producto.getCategoria().getNombre());
    }

}
