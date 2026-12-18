package com.coffee.backend.services;

import java.util.List;

import com.coffee.backend.dto.ProductoRequest;
import com.coffee.backend.dto.ProductoResponse;

public interface ProductoService {

    ProductoResponse crearProducto(ProductoRequest request);

    List<ProductoResponse> listarProductos();

    ProductoResponse actualizarProducto(Long id, ProductoRequest request);

    boolean eliminarProducto(Long id);

    boolean restaurarProducto(Long id);

    ProductoResponse buscarProducto(Long id);

    public List<ProductoResponse> listarProductosPorCategoria(Long id);

}
