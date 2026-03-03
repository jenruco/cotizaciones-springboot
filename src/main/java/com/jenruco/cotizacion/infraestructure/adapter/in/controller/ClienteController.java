package com.jenruco.cotizacion.infraestructure.adapter.in.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jenruco.cotizacion.domain.port.in.ClienteService;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ClienteReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarClienteReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ClienteResDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@Tag(name = "Clientes", description = "Operaciones sobre los Clientes")
public class ClienteController {

    private final ClienteService clienteService;

    /**
     * Crea un nuevo cliente en el sistema.
     *
     * @param clienteReq {@link ClienteReqDto} con los datos del cliente a registrar.
     *                   Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link ClienteResDto} con la información del cliente creado.
     *
     * @throws CustomException si el RUC no es válido
     *         o si ocurre un error de integridad de datos.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PostMapping
    @Operation(summary = "Crear nuevo cliente", description = "EndPoint que permite la creación de un nuevo cliente")
    public ResponseEntity<ClienteResDto> crearCliente(@RequestBody @Valid ClienteReqDto clienteReq) {
        ClienteResDto cliente = clienteService.crearCliente(clienteReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    /**
     * Edita los datos de un cliente existente.
     *
     * <p>Valida el RUC antes de actualizar el registro. Si el cliente no existe
     * o el RUC no es válido, se lanza una {@link CustomException}.</p>
     *
     * @param id         Identificador único del cliente a editar.
     * @param clienteReq {@link ClienteReqDto} con los nuevos datos del cliente.
     *                   Los campos son validados con {@code @Valid} antes de ingresar al servicio.
     *
     * @return {@link ResponseEntity} con status {@code 201 Created} y el cuerpo
     *         {@link ClienteResDto} con la información actualizada del cliente.
     *
     * @throws CustomException si el identificador es nulo, el RUC no es válido,
     *         o el cliente no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @PutMapping("/{id}")
    @Operation(summary = "Editar cliente", description = "EndPoint que permite la edición de un cliente")
    public ResponseEntity<ClienteResDto> editarCliente(@PathVariable Long id, @RequestBody @Valid ClienteReqDto clienteReq) {
        ClienteResDto cliente = clienteService.editarCliente(id, clienteReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    /**
     * Obtiene la lista de todos los clientes registrados en el sistema.
     *
     * <p>Retorna todos los clientes independientemente de su estado (activos e inactivos).</p>
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link List} de {@link ClienteResDto} con la información de todos los clientes.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @GetMapping
    @Operation(summary = "Obtener todos los clientes", description = "EndPoint que permite obtener todos los clientes")
    public ResponseEntity<List<ClienteResDto>> obtTodosClientes() {
        List<ClienteResDto> listaClientes = clienteService.obtTodosClientes();
        return ResponseEntity.status(HttpStatus.OK).body(listaClientes);
    }

    /**
     * Obtiene la información de un cliente por su identificador.
     *
     * @param id Identificador único del cliente a consultar.
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link ClienteResDto} con la información del cliente encontrado.
     *
     * @throws CustomException si el identificador es nulo o el cliente no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por id", description = "EndPoint que permite obtener un cliente por su id")
    public ResponseEntity<ClienteResDto> obtClienteById(@PathVariable Long id) {
        ClienteResDto cliente = clienteService.obtClienteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }

    /**
     * Realiza la eliminación lógica (soft-delete) de un cliente.
     *
     * <p>No elimina el registro físicamente de la base de datos, sino que
     * actualiza el campo {@code estado} a {@code 'I'} (inactivo).</p>
     *
     * @param id         Identificador único del cliente a eliminar.
     * @param clienteReq {@link EliminarClienteReqDto} con el usuario que ejecuta la operación.
     *
     * @return {@link ResponseEntity} con status {@code 200 OK} y el cuerpo
     *         {@link ClienteResDto} con la información del cliente tras la eliminación.
     *
     * @throws CustomException si el identificador es nulo o el cliente no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente", description = "EndPoint que permite la eliminación lógica (soft-delete) de un cliente")
    public ResponseEntity<ClienteResDto> eliminarCliente(@PathVariable Long id, @RequestBody @Valid EliminarClienteReqDto clienteReq) {
        ClienteResDto cliente = clienteService.eliminarCliente(id, clienteReq);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }
}
