package com.AP.FranquiciaSupermercados.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//solo para uso interno / dar respuestas no va en las bases de datos , en este caso todo
public class productoDto {

    private long id;
    private String nombre;
    private String categoria;
    private double precio;
    private int cantidad;
}
