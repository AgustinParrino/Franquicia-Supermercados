package com.AP.FranquiciaSupermercados.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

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

    //de la clase detalles Venta lo mapeamos y tenemos la direccionalidad
    @OneToMany(mappedBy = "venta")
    private List<DetallesVenta> detalle= new ArrayList<>();


}
