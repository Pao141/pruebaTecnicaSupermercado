package com.paola.PruebaTecSuperMercado.service;

import com.paola.PruebaTecSuperMercado.dto.ProductoDTO;
import com.paola.PruebaTecSuperMercado.dto.VentaDTO;

import java.util.List;

public interface IProductoService {
    List<ProductoDTO> traerProductos();
    ProductoDTO crearProducto(ProductoDTO productoDTO);
    ProductoDTO actualizarProducto(Long id, ProductoDTO productoDTO);
    void eliminarProducto(Long id);
}
