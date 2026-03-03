package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request;

import java.util.List;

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
public class EditarCotizacionReqDto {

    @NotNull(message = "El id del cliente es obligatorio")
    @Positive(message = "El id del cliente no puede ser negativo")
    @Schema(example = "1")
    private Long clienteId;

    @NotBlank(message = "El código es obligatorio")
	@Size(max = 50, message = "El código no puede exceder los 50 caracteres")
    @Schema(example = "001")
    private String codigo;

    @Size(max = 1, message = "El estado no puede exceder los 1 caracter")
    @Schema(example = "A")
    private String estado;

    @NotBlank(message = "El usuario de creación es obligatorio")
	@Size(max = 50, message = "El usuario de creación no puede exceder los 50 caracteres")
    @Schema(example = "admin")
    private String usrCreacion;

    private List<EditarCotizacionDetalleReqDto> detalle;
}
