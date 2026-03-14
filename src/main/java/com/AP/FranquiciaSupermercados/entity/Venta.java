package com.AP.FranquiciaSupermercados.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

//una sucursal puede tener muchas ventas  , de esta parte seria manytoOne
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;
    private String estado;
    @ManyToOne
    private Sucursal sucursal;
    private double total;

}
