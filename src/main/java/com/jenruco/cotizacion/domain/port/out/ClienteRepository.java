package com.jenruco.cotizacion.domain.port.out;

import java.util.List;

import com.jenruco.cotizacion.domain.model.Cliente;

public interface ClienteRepository {
    Cliente save(Cliente cliente);
    Cliente findById(Long id);
    List<Cliente> findAll();
    
}
