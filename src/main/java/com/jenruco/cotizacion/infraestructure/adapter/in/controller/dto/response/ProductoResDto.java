package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoResDto {
    private Long id;
    private String nombre;
    private BigDecimal costo;
    private BigDecimal pvp;
    private String estado;
}
