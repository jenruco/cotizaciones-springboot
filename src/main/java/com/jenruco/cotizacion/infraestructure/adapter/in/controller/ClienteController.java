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

    @PostMapping
    @Operation(summary = "Crear nuevo cliente", description = "EndPoint que permite la creación de un nuevo cliente")
    public ResponseEntity<ClienteResDto> crearCliente(@RequestBody @Valid ClienteReqDto clienteReq) {
        ClienteResDto cliente = clienteService.crearCliente(clienteReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Editar cliente", description = "EndPoint que permite la edición de un cliente")
    public ResponseEntity<ClienteResDto> editarCliente(@PathVariable Long id, @RequestBody @Valid ClienteReqDto clienteReq) {
        ClienteResDto cliente = clienteService.editarCliente(id, clienteReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los clientes", description = "EndPoint que permite obtener todos los clientes")
    public ResponseEntity<List<ClienteResDto>> obtTodosClientes() {
        List<ClienteResDto> listaClientes = clienteService.obtTodosClientes();
        return ResponseEntity.status(HttpStatus.OK).body(listaClientes);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por id", description = "EndPoint que permite obtener un cliente por su id")
    public ResponseEntity<ClienteResDto> obtClienteById(@PathVariable Long id) {
        ClienteResDto cliente = clienteService.obtClienteById(id);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cliente", description = "EndPoint que permite la eliminación lógica (soft-delete) de un cliente")
    public ResponseEntity<ClienteResDto> eliminarCliente(@PathVariable Long id, @RequestBody @Valid EliminarClienteReqDto clienteReq) {
        ClienteResDto cliente = clienteService.eliminarCliente(id, clienteReq);
        return ResponseEntity.status(HttpStatus.OK).body(cliente);
    }
}
