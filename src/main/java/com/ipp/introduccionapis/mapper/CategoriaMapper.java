package com.ipp.introduccionapis.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ipp.introduccionapis.dto.CategoriaDTO;
import com.ipp.introduccionapis.entity.Categoria;

@Component
public class CategoriaMapper {
    
    @Autowired
    private ModelMapper modelMapper;

    public Categoria toEntity(CategoriaDTO categoriaDTO){
        return modelMapper.map(categoriaDTO, Categoria.class);
    }

    public CategoriaDTO toDTO(Categoria categoria){
        return modelMapper.map(categoria, CategoriaDTO.class);
    }
}
