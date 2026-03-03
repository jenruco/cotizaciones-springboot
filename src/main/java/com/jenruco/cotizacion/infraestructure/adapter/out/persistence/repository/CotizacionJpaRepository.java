package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionEntity;

@Repository
public interface CotizacionJpaRepository extends JpaRepository<CotizacionEntity, Long> {
    boolean existsByCodigo(String codigo);
}
