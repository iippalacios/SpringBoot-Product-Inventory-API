package com.ipp.introduccionapis.dto;

import com.ipp.introduccionapis.entity.Categoria;
import com.ipp.introduccionapis.entity.EstadoProducto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {
    
    private Long idProducto;

    @NotBlank(message = "EL NOMBRE DEL PRODUCTO NO PUEDE ESTAR VACÍO")
    @Size(max = 100, message = "EL NOMBRE DEL PRODUCTO NO DEBE EXCEDER 100 CARACTERES")
    private String nombreProducto;

    @Size(max = 255, message = "LA DESCRIPCION DEL PRODUCTO NO PUEDE EXCEDER 255 CARACTERES")
    private String descripcion;
    
    @NotNull
    @Min(value = 0, message = "EL PRECIO DEBER SER MAYOR O IGUAL A 0")
    private Double precio;

    @NotNull(message = "LA CANTIDAD ES OBLIGATORIA")
    @Min(value = 1, message = "LA CANTIDAD DEBE AL MENOS 1")
    private int cantidad;

    @NotNull(message = "EL ESTADO DEL PRODUCTO ES OBLIGATORIO")
    private EstadoProducto estadoProducto;

    private Categoria categoria;
}
