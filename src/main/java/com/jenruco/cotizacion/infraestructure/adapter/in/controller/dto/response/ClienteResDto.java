package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteResDto {
    private Long id;
    private String ruc;
    private String nombre;
    private String email;
    private String telefono;
    private String estado;
}
