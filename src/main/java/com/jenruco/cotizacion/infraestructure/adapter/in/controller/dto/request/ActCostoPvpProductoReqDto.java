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
public class ActCostoPvpProductoReqDto {

    @NotNull(message = "El costo es obligatorio")
    @Positive(message = "El costo no puede ser negativo")
    @Schema(example = "1.50")
    private BigDecimal costo;

    @NotNull(message = "El pvp es obligatorio")
    @Positive(message = "El pvp no puede ser negativo")
    @Schema(example = "1.50")
    private BigDecimal pvp;

    @NotBlank(message = "El usuario de creación es obligatorio")
	@Size(max = 50, message = "El usuario de creación no puede exceder los 50 caracteres")
    @Schema(example = "admin")
    private String usrCreacion;
}
