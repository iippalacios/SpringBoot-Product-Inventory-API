package com.ipp.introduccionapis.service.impl;

import java.util.List;
import java.util.Optional;

import com.ipp.introduccionapis.exceptions.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipp.introduccionapis.dto.ProductoDTO;
import com.ipp.introduccionapis.entity.Categoria;
import com.ipp.introduccionapis.entity.EstadoProducto;
import com.ipp.introduccionapis.entity.Producto;
import com.ipp.introduccionapis.exceptions.ResourceNotFundException;
import com.ipp.introduccionapis.mapper.ProductoMapper;
import com.ipp.introduccionapis.repository.CategoriaRepository;
import com.ipp.introduccionapis.repository.ProductoRepository;
import com.ipp.introduccionapis.service.ProductoService;

@Service
public class ProductoServiceImpl implements ProductoService{

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoMapper productoMapper;

    @Override
    public ProductoDTO actualizarProducto(Long idProducto, ProductoDTO productoDTO) {
        Producto productoExistente = productoRepository.findByIdProducto(idProducto).orElseThrow(() -> new ResourceNotFundException("Producto con ID " + idProducto + " No Encontrado"));
        
        productoExistente.setNombreProducto(productoDTO.getNombreProducto());
        productoExistente.setDescripcionProducto(productoDTO.getDescripcion());
        productoExistente.setPrecio(productoDTO.getPrecio());
        productoExistente.setCantidad(productoDTO.getCantidad());
        productoExistente.setEstadoProducto(productoDTO.getEstadoProducto());;

        if(productoDTO.getCategoria() != null && productoDTO.getCategoria().getIdCategoria() != null){
            Categoria categoria = categoriaRepository.findById(productoDTO.getCategoria().getIdCategoria()).orElseThrow(() -> new ResourceNotFundException("CATEGORIA CON ID NO ENCONTRADA"));
            productoExistente.setCategoria(categoria);
        }
        
        Producto productoActualizado = productoRepository.save(productoExistente);
        return productoMapper.toDTO(productoActualizado);
    }

    @Override
    public void eliminarProducto(Long idProducto) {
        productoRepository.findByIdProducto(idProducto).orElseThrow(() -> new ResourceNotFundException("Producto con ID " + idProducto + " No Encontrado"));
        productoRepository.deleteById(idProducto);
    }

    @Override
    public List<ProductoDTO> listarProductos() {
        List<Producto> productos = productoRepository.findAll();
        return productos.stream().map(productoMapper::toDTO).toList();
    }

    @Override
    public Optional<ProductoDTO> buscarPorNombre(String nombre) {
        Optional<Producto> producto = productoRepository.findByNombreProducto(nombre);
        return producto.map(productoMapper::toDTO);
    }

    @Override
    public Optional<ProductoDTO> buscarPorId(Long idProducto) {
        Optional<Producto> producto = productoRepository.findByIdProducto(idProducto);
        return producto.map(productoMapper::toDTO);
    }

    @Override
    public ProductoDTO cambiarEstadoProducto(Long idProducto, EstadoProducto nuevoEstadoProducto) {
        Producto productoExistente = productoRepository.findByIdProducto(idProducto).orElseThrow(() -> new ResourceNotFundException("Producto con ID " + idProducto + " No Encontrado"));
        productoExistente.setEstadoProducto(nuevoEstadoProducto);

        Producto productoActualizado = productoRepository.save(productoExistente);

        return productoMapper.toDTO(productoActualizado);
    }

    @Override
    public List<ProductoDTO> obtenerProductosPorEstado(EstadoProducto estadoProducto) {
        List<Producto> productos = productoRepository.findByEstadoProducto(estadoProducto);

        return productos.stream().map(productoMapper::toDTO).toList();
    }

    @Override
    public ProductoDTO registrarProducto(Long categoriaId, ProductoDTO productoDTO) {
        Categoria categoria = categoriaRepository.findById(categoriaId).orElseThrow(() -> new ResourceNotFundException("CATEGORIA CON ID " + categoriaId + " NO ENCONTRADA"));
    
        if(productoDTO.getPrecio() == null || productoDTO.getPrecio() <= 0){
            throw new BadRequestException("EL PRECIO DEBE SER MAYOR QUE 0");
        }

        Producto producto = productoMapper.toEntity(productoDTO);
        productoDTO.setCategoria(categoria);

        Producto productoGuardado = productoRepository.save(producto);
        return productoMapper.toDTO(productoGuardado);
    }
    
}
