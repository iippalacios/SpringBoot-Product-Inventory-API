package com.ipp.introduccionapis.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ipp.introduccionapis.dto.ProductoDTO;
import com.ipp.introduccionapis.entity.EstadoProducto;

@Service
public interface ProductoService {
    
    ProductoDTO registrarProducto(Long categoriaId, ProductoDTO productoDTO);

    ProductoDTO actualizarProducto(Long idProducto, ProductoDTO productoDTO);

    void eliminarProducto(Long idProducto);

    List<ProductoDTO> listarProductos();

    Optional<ProductoDTO> buscarPorNombre(String nombre);

    Optional<ProductoDTO> buscarPorId(Long idProducto);

    ProductoDTO cambiarEstadoProducto(Long idProducto, EstadoProducto nuevoEstadoProducto);

    List<ProductoDTO> obtenerProductosPorEstado(EstadoProducto estadoProducto);
}
