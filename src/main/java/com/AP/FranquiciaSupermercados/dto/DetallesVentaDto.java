package com.AP.FranquiciaSupermercados.dto;

import com.AP.FranquiciaSupermercados.entity.Producto;
import com.AP.FranquiciaSupermercados.entity.Venta;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DetallesVentaDto {
    private Long id;//del detalle
    private String nombreProduct;//queremos saber el nombre del producto que obtenemos
    private Integer cantidadProducto;
    private Double subtotal;
    private Double Precio;

}
