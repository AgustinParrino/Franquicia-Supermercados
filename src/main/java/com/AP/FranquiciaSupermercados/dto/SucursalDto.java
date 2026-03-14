package com.AP.FranquiciaSupermercados.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//que necesito saber
public class SucursalDto {
    private Long id;
    private String nombre;
    private String direccion;
}
