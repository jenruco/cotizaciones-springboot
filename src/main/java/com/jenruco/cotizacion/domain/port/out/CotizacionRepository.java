package com.jenruco.cotizacion.domain.port.out;

import java.util.List;

import com.jenruco.cotizacion.domain.model.Cotizacion;

public interface CotizacionRepository {
    Cotizacion save(Cotizacion cotizacion);
    Cotizacion findById(Long id);
    List<Cotizacion> findAll();
    boolean existsByCodigo(String codigo);
}
