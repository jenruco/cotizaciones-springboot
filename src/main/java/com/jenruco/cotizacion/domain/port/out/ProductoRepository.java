package com.jenruco.cotizacion.domain.port.out;

import java.util.List;

import com.jenruco.cotizacion.domain.model.Producto;

public interface ProductoRepository {
    Producto save(Producto producto);
    Producto findById(Long id);
    List<Producto> findAll();
}
