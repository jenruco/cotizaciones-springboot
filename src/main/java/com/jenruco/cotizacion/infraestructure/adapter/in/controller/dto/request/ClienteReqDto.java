package com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteReqDto {

    @NotBlank(message = "El ruc es obligatorio")
	@Size(max = 13, message = "El ruc no puede exceder los 13 caracteres")
    private String ruc;

    @NotBlank(message = "El nombre es obligatorio")
	@Size(max = 150, message = "El nombre no puede exceder los 150 caracteres")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
	@Size(max = 150, message = "El email no puede exceder los 150 caracteres")
    @Email(message = "El email es inválido")
    private String email;

    @Size(max = 20, message = "El teléfono no puede exceder los 20 caracteres")
    @Schema(example = "0999999999")
    private String telefono;

    @Size(max = 1, message = "El estado no puede exceder los 1 caracter")
    @Schema(example = "A")
    private String estado;

    @NotBlank(message = "El usuario de creación es obligatorio")
	@Size(max = 50, message = "El usuario de creación no puede exceder los 50 caracteres")
    @Schema(example = "admin")
    private String usrCreacion;
}
