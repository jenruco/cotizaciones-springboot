package com.jenruco.cotizacion.domain.model;

import java.math.BigDecimal;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cotizacion extends Auditoria {
    private Long id;
    private Cliente cliente;
    private String codigo;
    private BigDecimal totalPvp;
    private BigDecimal totalCosto;
    private BigDecimal rentabilidad;
    private String estado;
    private List<CotizacionDetalle> detalles;
}
