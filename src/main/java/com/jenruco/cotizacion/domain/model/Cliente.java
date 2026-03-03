package com.jenruco.cotizacion.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cliente extends Auditoria {
    private Long id;
    private String ruc;
    private String nombre;
    private String email;
    private String telefono;
    private String estado;
}
