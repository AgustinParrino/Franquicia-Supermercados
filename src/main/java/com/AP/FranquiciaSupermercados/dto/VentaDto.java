package com.AP.FranquiciaSupermercados.dto;

import com.AP.FranquiciaSupermercados.entity.Sucursal;
import jakarta.persistence.ManyToOne;
import  java.util.List;
import java.time.LocalDate;

public class VentaDto {

    private Long id;// id de la venta para devolver

    private LocalDate fecha;   //fecha de la venta

    private String estado; //estado de la venta , cancelado aprobado etc
    //datos de la sucursal , solo necesitamos su id
    private Long sucursalID;

    private List<DetallesVentaDto> detalle; //listemos los detalles que necesitemos

}
