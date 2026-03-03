package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response;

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
public class CotizacionResDto {
    private Long id;
    private ClienteResDto cliente;
    private String codigo;
    private BigDecimal totalPvp;
    private BigDecimal totalCosto;
    private BigDecimal rentabilidad;
    private String estado;
    private List<CotizacionDetalleResDto> detalles;
}
