package com.ipp.introduccionapis.service;

import java.util.List;
import java.util.Optional;

import com.ipp.introduccionapis.dto.CategoriaDTO;
import com.ipp.introduccionapis.exceptions.BadRequestException;

public interface CategoriaService {
    
    CategoriaDTO crearCategoria(CategoriaDTO categoriaDTO) throws BadRequestException;

    List<CategoriaDTO> listarCategorias ();

    Optional<CategoriaDTO> obtenerCategoriaPorId(Long idCategoria);

    CategoriaDTO actualizarCategoria(Long idCategoria, CategoriaDTO categoriaDTO);

    void eliminarCategoria(Long idCategoria);
}
