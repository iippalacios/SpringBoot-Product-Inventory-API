package com.ipp.introduccionapis.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaDTO {
    
    private Long idCategoria;

    @NotBlank(message = "EL NOMBRE DE LA CATEGORIA ES OBLIGATORIO")
    @Size(min = 3, max = 50, message = ("EL NOMBRE DE LA CATEGORIA DEBE TENER ENTRE 3 Y 50 CARACTERES"))
    private String nombreCategoria;
    
}
