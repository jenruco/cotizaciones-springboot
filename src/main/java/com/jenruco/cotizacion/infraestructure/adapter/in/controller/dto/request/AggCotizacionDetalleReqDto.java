package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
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
    @Schema(example = "1")
    private Long productoId;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad no puede ser negativo")
    @Schema(example = "10")
    private BigDecimal cantidad;

    @Size(max = 1, message = "El estado no puede exceder los 1 caracter")
    @Schema(example = "A")
    private String estado;

    @NotBlank(message = "El usuario de creación es obligatorio")
	@Size(max = 50, message = "El usuario de creación no puede exceder los 50 caracteres")
    @Schema(example = "admin")
    private String usrCreacion;
}
