package com.jenruco.cotizacion.infraestructure.adapter.out.persistence;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.domain.model.Cotizacion;
import com.jenruco.cotizacion.domain.port.out.CotizacionRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionEntity;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper.CotizacionEntityMapper;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository.CotizacionJpaRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CotizacionRepositoryImpl implements CotizacionRepository {
    private final CotizacionJpaRepository cotizacionRepository;
    private final CotizacionEntityMapper cotizacionEntityMapper;

    @Override
    public Cotizacion save(Cotizacion cotizacion) {
        CotizacionEntity cotizacionEntity = cotizacionEntityMapper.toEntity(cotizacion);
        CotizacionEntity cotizacionGuardado = cotizacionRepository.save(cotizacionEntity);
        return cotizacionEntityMapper.toModel(cotizacionGuardado);
    }

    @Override
    public Cotizacion findById(Long id) {
        CotizacionEntity cotizacion = cotizacionRepository.findById(id).orElseThrow(
            () -> new CustomException("Cotización no encontrada", HttpStatus.NOT_FOUND.value())
        );

        return cotizacionEntityMapper.toModel(cotizacion);
    }

    @Override
    public List<Cotizacion> findAll() {
        List<CotizacionEntity> listaCotizacions = cotizacionRepository.findAll();
        return cotizacionEntityMapper.toModelList(listaCotizacions);
    }

    @Override
    public boolean existsByCodigo(String codigo) {
        return cotizacionRepository.existsByCodigo(codigo);
    }
}
