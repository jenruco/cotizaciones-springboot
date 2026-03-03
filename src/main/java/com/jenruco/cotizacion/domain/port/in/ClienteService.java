package com.jenruco.cotizacion.domain.port.in;

import java.util.List;

import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ClienteReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarClienteReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ClienteResDto;

public interface ClienteService {
    ClienteResDto crearCliente(ClienteReqDto cliente);
    ClienteResDto editarCliente(Long id, ClienteReqDto cliente);
    List<ClienteResDto> obtTodosClientes();
    ClienteResDto obtClienteById(Long id);
    ClienteResDto eliminarCliente(Long id, EliminarClienteReqDto eliminarClienteReq);
}
