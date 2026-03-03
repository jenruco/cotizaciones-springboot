package com.jenruco.cotizacion.infraestructure.adapter.out.persistence;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;

import com.jenruco.cotizacion.domain.model.CotizacionDetalle;
import com.jenruco.cotizacion.domain.port.out.CotizacionDetalleRepository;
import com.jenruco.cotizacion.exception.CustomException;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionDetalleEntity;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper.CotizacionDetalleEntityMapper;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.repository.CotizacionDetalleJpaRepository;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class CotizacionDetalleRepositoryImpl implements CotizacionDetalleRepository {
    private final CotizacionDetalleJpaRepository cotizacionDetalleRepository;
    private final CotizacionDetalleEntityMapper cotizacionDetalleEntityMapper;
    private final static Logger log = LoggerFactory.getLogger(CotizacionDetalleRepositoryImpl.class);

    @Override
    public CotizacionDetalle save(CotizacionDetalle cotizacionDetalle) {
        CotizacionDetalleEntity cotizacionEntity = cotizacionDetalleEntityMapper.toEntity(cotizacionDetalle);
        CotizacionDetalleEntity cotizacionGuardado = cotizacionDetalleRepository.save(cotizacionEntity);
        return cotizacionDetalleEntityMapper.toModel(cotizacionGuardado);
    }

    @Override
    public CotizacionDetalle findById(Long id) {
        CotizacionDetalleEntity cotizacionDetalle = cotizacionDetalleRepository.findById(id).orElseThrow(
            () -> new CustomException("Cotización detalle no encontrada", HttpStatus.NOT_FOUND.value())
        );

        return cotizacionDetalleEntityMapper.toModel(cotizacionDetalle);
    }

    @Override
    public List<CotizacionDetalle> findAll() {
        List<CotizacionDetalleEntity> listacotizacions = cotizacionDetalleRepository.findAll();
        return cotizacionDetalleEntityMapper.toModelList(listacotizacions);
    }

    @Override
    public void saveAll(List<CotizacionDetalle> lista) {
        log.info("cotizaciones legaaaaa: {}", lista);
        List<CotizacionDetalleEntity> listaCotizacionEntity = cotizacionDetalleEntityMapper.toEntityList(lista);
        log.info("cotizaciones detalesss: {}", listaCotizacionEntity);
        cotizacionDetalleRepository.saveAll(listaCotizacionEntity);
    }

    @Override
    public List<CotizacionDetalle> findByCotizacionId(Long id) {
        List<CotizacionDetalleEntity> listacotizacions = cotizacionDetalleRepository.findByCotizacionId(id);
        return cotizacionDetalleEntityMapper.toModelList(listacotizacions);
    }
}
