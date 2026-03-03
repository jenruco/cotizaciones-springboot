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
public class CotizacionDetalleResDto {
    private Long id;
    private ProductoResDto producto;
    private BigDecimal costoUnitario;
	private BigDecimal pvpUnitario;
    private BigDecimal cantidad;
    private BigDecimal subtotal;
    private String estado;
}
