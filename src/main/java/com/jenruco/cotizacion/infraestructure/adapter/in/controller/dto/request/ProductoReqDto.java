package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoReqDto {

    @NotBlank(message = "El nombre es obligatorio")
	@Size(max = 150, message = "El nombre no puede exceder los 150 caracteres")
    private String nombre;

    @NotNull(message = "El costo es obligatorio")
    @Positive(message = "El costo no puede ser negativo")
    private BigDecimal costo;

    @NotNull(message = "El pvp es obligatorio")
    @Positive(message = "El pvp no puede ser negativo")
    private BigDecimal pvp;

    @Size(max = 1, message = "El estado no puede exceder los 1 caracter")
    private String estado;

    @NotBlank(message = "El usuario de creación es obligatorio")
	@Size(max = 50, message = "El usuario de creación no puede exceder los 50 caracteres")
    private String usrCreacion;
}
