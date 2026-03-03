package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.ProductoEntity;

@Repository
public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, Long> {
    
}
