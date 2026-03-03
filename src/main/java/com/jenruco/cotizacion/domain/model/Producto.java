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
public class Producto extends Auditoria {
    private Long id;
    private String nombre;
    private BigDecimal costo;
    private BigDecimal pvp;
    private String estado;
}
