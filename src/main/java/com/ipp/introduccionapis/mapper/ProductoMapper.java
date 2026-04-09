package com.ipp.introduccionapis.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ipp.introduccionapis.dto.ProductoDTO;
import com.ipp.introduccionapis.entity.Producto;

@Component
public class ProductoMapper {
    
    @Autowired
    private ModelMapper modelMapper;

    //CONVERTIR PRODUCTO DTO A ENTIDAD
    public Producto toEntity(ProductoDTO productoDTO){
        return modelMapper.map(productoDTO, Producto.class);
    }

    //ACTUALIZAR PRODUCTO EXISTENTE
    public void toEntity(ProductoDTO productoDTO, Producto productoExistente){
        modelMapper.map(productoDTO, productoExistente);
    }

    //CONVERTIR PRODUCTO ENTIDAD A DTO
    public ProductoDTO toDTO(Producto producto){
        return modelMapper.map(producto, ProductoDTO.class);
    }
}
