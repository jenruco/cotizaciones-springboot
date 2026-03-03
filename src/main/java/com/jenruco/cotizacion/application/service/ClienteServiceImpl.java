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

    /**
     * Crea un nuevo cliente en el sistema.
     *
     * @param clienteReq {@link ClienteReqDto} con los datos del cliente a registrar.
     *
     * @return {@link ClienteResDto} con la información del cliente creado.
     *
     * @throws CustomException si el RUC no es válido
     *         o si ocurre un error de integridad de datos.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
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

    /**
     * Edita los datos de un cliente existente.
     *
     * <p>Valida el RUC antes de actualizar el registro. Si el cliente no existe
     * o el RUC no es válido, se lanza una {@link CustomException}.</p>
     *
     * @param id         Identificador único del cliente a editar.
     * @param clienteReq {@link ClienteReqDto} con los nuevos datos del cliente.
     *
     * @return {@link ClienteResDto} con la información actualizada del cliente.
     *
     * @throws CustomException si el identificador es nulo, el RUC no es válido,
     *         o el cliente no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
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

    /**
     * Obtiene la lista de todos los clientes registrados en el sistema.
     *
     * <p>Retorna todos los clientes independientemente de su estado (activos e inactivos).</p>
     *
     * @return {@link List} de {@link ClienteResDto} con la información de todos los clientes.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @Override
    public List<ClienteResDto> obtTodosClientes() {
        List<Cliente> listaClientes = clienteRepository.findAll();
        return clienteMapper.toDtoList(listaClientes);
    }

    /**
     * Obtiene la información de un cliente por su identificador.
     *
     * @param id Identificador único del cliente a consultar.
     *
     * @return {@link ClienteResDto} con la información del cliente encontrado.
     *
     * @throws CustomException si el identificador es nulo o el cliente no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
    @Override
    public ClienteResDto obtClienteById(Long id) {
        if(id == null) {
            throw new CustomException("El identificador es obligatorio", HttpStatus.BAD_REQUEST.value());
        }
        Cliente cliente = clienteRepository.findById(id);
        return clienteMapper.toDto(cliente);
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
     * @return {@link ClienteResDto} con la información del cliente tras la eliminación.
     *
     * @throws CustomException si el identificador es nulo o el cliente no existe.
     *
     * @author Henry Pérez
     * @version 1.0
     * @since 02-03-2026
     * 
     */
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
