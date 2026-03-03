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
public class AggCotizacionDetalleReqDto {

    @NotNull(message = "El id del producto es obligatorio")
    @Positive(message = "El id del producto no puede ser negativo")
    private Long productoId;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad no puede ser negativo")
    private BigDecimal cantidad;

    @Size(max = 1, message = "El estado no puede exceder los 1 caracter")
    private String estado;

    @NotBlank(message = "El usuario de creación es obligatorio")
	@Size(max = 50, message = "El usuario de creación no puede exceder los 50 caracteres")
    private String usrCreacion;
}
