package com.coffee.backend.services;

import java.util.List;

import com.coffee.backend.dto.ProductoRequest;
import com.coffee.backend.dto.ProductoResponse;

public interface ProductoService {

    ProductoResponse crearProducto(ProductoRequest request);

    List<ProductoResponse> listarProductos();

    boolean eliminarProducto(Long id);

    ProductoResponse actualizarProducto(Long id, ProductoRequest request);

    ProductoResponse buscarProducto(Long id);

}
