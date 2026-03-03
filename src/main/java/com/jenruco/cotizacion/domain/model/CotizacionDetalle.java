package com.jenruco.cotizacion.domain.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CotizacionDetalle extends Auditoria {
    private Long id;
    private Cotizacion cotizacion;
    private Producto producto;
    private BigDecimal costoUnitario;
	private BigDecimal pvpUnitario;
    private BigDecimal cantidad;
    private BigDecimal subtotal;
    private String estado;
}
