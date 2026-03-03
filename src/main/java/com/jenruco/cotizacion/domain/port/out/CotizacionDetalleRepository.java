package com.jenruco.cotizacion.domain.port.out;

import java.util.List;

import com.jenruco.cotizacion.domain.model.CotizacionDetalle;

public interface CotizacionDetalleRepository {
    CotizacionDetalle save(CotizacionDetalle cotizacion);
    CotizacionDetalle findById(Long id);
    List<CotizacionDetalle> findAll();
    List<CotizacionDetalle> findByCotizacionId(Long id);
    void saveAll(List<CotizacionDetalle> lista);
}
