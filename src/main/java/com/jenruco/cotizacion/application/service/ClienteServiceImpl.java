package com.jenruco.cotizacion.application.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jenruco.cotizacion.domain.model.Cliente;
import com.jenruco.cotizacion.domain.port.in.ClienteService;
import com.jenruco.cotizacion.domain.port.out.ClienteRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.ClienteReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.request.EliminarClienteReqDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ClienteResDto;
import com.jenruco.cotizacion.infraestructure.adapter.in.mapper.ClienteMapper;
import com.jenruco.cotizacion.util.validator.ValidarRuc;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final ValidarRuc validarRuc;

    @Override
    @Transactional
    public ClienteResDto crearCliente(ClienteReqDto clienteReq) {
        //valida ruc
        if(!validarRuc.validarRuc(clienteReq.getRuc())) {
            throw new CustomException("El ruc no es válido", HttpStatus.BAD_REQUEST.value());
        }
        Cliente cliente = new Cliente();
        cliente.setRuc(clienteReq.getRuc());
        cliente.setNombre(clienteReq.getNombre());
        cliente.setEmail(clienteReq.getEmail());
        cliente.setTelefono(clienteReq.getTelefono());
        cliente.setEstado(clienteReq.getEstado());
        cliente.setUsrCreacion(clienteReq.getUsrCreacion());
        cliente.setFeCreacion(LocalDateTime.now());

        Cliente clienteRes = clienteRepository.save(cliente);
        return clienteMapper.toDto(clienteRes);
    }

    @Override
    @Transactional
    public ClienteResDto editarCliente(Long id, ClienteReqDto clienteReq) {
        //valida ruc
        if(!validarRuc.validarRuc(clienteReq.getRuc())) {
            throw new CustomException("El ruc no es válido", HttpStatus.BAD_REQUEST.value());
        }
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Cliente cliente = clienteRepository.findById(id);

        cliente.setRuc(clienteReq.getRuc());
        cliente.setNombre(clienteReq.getNombre());
        cliente.setEmail(clienteReq.getEmail());
        cliente.setTelefono(clienteReq.getTelefono());
        cliente.setEstado(clienteReq.getEstado());
        cliente.setUsrUltMod(clienteReq.getUsrCreacion());
        cliente.setFeUltMod(LocalDateTime.now());

        Cliente clienteRes = clienteRepository.save(cliente);
        return clienteMapper.toDto(clienteRes);
    }

    @Override
    public List<ClienteResDto> obtTodosClientes() {
        List<Cliente> listaClientes = clienteRepository.findAll();
        return clienteMapper.toDtoList(listaClientes);
    }

    @Override
    public ClienteResDto obtClienteById(Long id) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Cliente cliente = clienteRepository.findById(id);
        return clienteMapper.toDto(cliente);
    }

    @Override
    @Transactional
    public ClienteResDto eliminarCliente(Long id, EliminarClienteReqDto eliminarClienteReq) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Cliente cliente = clienteRepository.findById(id);

        cliente.setEstado("I");
        cliente.setUsrUltMod(eliminarClienteReq.getUsrCreacion());
        cliente.setFeUltMod(LocalDateTime.now());

        Cliente clienteRes = clienteRepository.save(cliente);
        return clienteMapper.toDto(clienteRes);
    }
}
