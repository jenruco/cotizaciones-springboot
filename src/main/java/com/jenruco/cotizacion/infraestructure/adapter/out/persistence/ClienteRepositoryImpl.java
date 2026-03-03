package com.jenruco.cotizacion.infraestructure.adapter.out.persistence;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.domain.model.Cliente;
import com.jenruco.cotizacion.domain.port.out.ClienteRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.ClienteEntity;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper.ClienteEntityMapper;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository.ClienteJpaRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class ClienteRepositoryImpl implements ClienteRepository {
    private final ClienteJpaRepository clienteRepository;
    private final ClienteEntityMapper clienteEntityMapper;

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity clienteEntity = clienteEntityMapper.toEntity(cliente);
        ClienteEntity clienteGuardado = clienteRepository.save(clienteEntity);
        return clienteEntityMapper.toModel(clienteGuardado);
    }

    @Override
    public Cliente findById(Long id) {
        ClienteEntity cliente = clienteRepository.findById(id).orElseThrow(
            () -> new CustomException("Cliente no encontrado", HttpStatus.NOT_FOUND.value())
        );

        return clienteEntityMapper.toModel(cliente);
    }

    @Override
    public List<Cliente> findAll() {
        List<ClienteEntity> listaClientes = clienteRepository.findAll();
        return clienteEntityMapper.toModelList(listaClientes);
    }
}
