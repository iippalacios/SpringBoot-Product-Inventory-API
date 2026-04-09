package com.ipp.introduccionapis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ipp.introduccionapis.entity.EstadoProducto;
import com.ipp.introduccionapis.entity.Producto;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{
    
    Optional<Producto> findByNombreProducto(String nombreProducto);
    Optional<Producto> findByIdProducto(Long idProducto);
    List<Producto> findByEstadoProducto(EstadoProducto estadoProducto);

}
