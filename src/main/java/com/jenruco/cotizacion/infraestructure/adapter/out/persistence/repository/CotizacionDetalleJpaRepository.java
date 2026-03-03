package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionDetalleEntity;

@Repository
public interface CotizacionDetalleJpaRepository extends JpaRepository<CotizacionDetalleEntity, Long> {
    List<CotizacionDetalleEntity> findByCotizacionId(Long id);
}
