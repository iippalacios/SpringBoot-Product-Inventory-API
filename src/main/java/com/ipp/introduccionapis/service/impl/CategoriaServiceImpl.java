package com.ipp.introduccionapis.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipp.introduccionapis.dto.CategoriaDTO;
import com.ipp.introduccionapis.entity.Categoria;
import com.ipp.introduccionapis.exceptions.BadRequestException;
import com.ipp.introduccionapis.exceptions.ResourceNotFundException;
import com.ipp.introduccionapis.mapper.CategoriaMapper;
import com.ipp.introduccionapis.repository.CategoriaRepository;
import com.ipp.introduccionapis.service.CategoriaService;

@Service
public class CategoriaServiceImpl implements CategoriaService{

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private CategoriaMapper categoriaMapper;

    @Override
    public CategoriaDTO crearCategoria(CategoriaDTO categoriaDTO) {
        if(categoriaRepository.existsByNombreCategoria(categoriaDTO.getNombreCategoria())){
            throw new BadRequestException("YA EXISTE UNA CATEGORIA CON ESE NOMBRE");
        }

        Categoria categoria = categoriaMapper.toEntity(categoriaDTO);

        Categoria nuevaCategoria = categoriaRepository.save(categoria);
        return categoriaMapper.toDTO(nuevaCategoria);
    }

    @Override
    public List<CategoriaDTO> listarCategorias() {
        List<Categoria> categorias = categoriaRepository.findAll();

        return categorias.stream().map(categoriaMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public Optional<CategoriaDTO> obtenerCategoriaPorId(Long idCategoria) {
        Optional<Categoria> categoria = categoriaRepository.findById(idCategoria);
        return categoria.map(categoriaMapper::toDTO);
    }

    @Override
    public CategoriaDTO actualizarCategoria(Long idCategoria, CategoriaDTO categoriaDTO) {
        Categoria categoriaExistente = categoriaRepository.findById(idCategoria).orElseThrow(() -> new ResourceNotFundException("CATEGORIA NO ENCONTRADA"));
    
        categoriaExistente.setNombreCategoria(categoriaDTO.getNombreCategoria());
        
        Categoria categoriaActualizada = categoriaRepository.save(categoriaExistente);
        return categoriaMapper.toDTO(categoriaActualizada);
    }

    @Override
    public void eliminarCategoria(Long idCategoria) {
        Optional<Categoria> categoriaExistente = categoriaRepository.findById(idCategoria);

        if(!categoriaExistente.isPresent()){
            throw new ResourceNotFundException("CATEGORIA NO ENCONTRADA");
        }

        categoriaRepository.deleteById(idCategoria);
    }
    
}
