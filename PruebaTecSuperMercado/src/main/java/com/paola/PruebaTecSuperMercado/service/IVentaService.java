package com.paola.PruebaTecSuperMercado.service;

import com.paola.PruebaTecSuperMercado.dto.SucursalDTO;
import com.paola.PruebaTecSuperMercado.dto.VentaDTO;

import java.util.List;

public interface IVentaService {
    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO ventaDTO);
    VentaDTO actualizarVenta(Long id, VentaDTO ventaDto);
    void eliminarVenta(Long id);
}
