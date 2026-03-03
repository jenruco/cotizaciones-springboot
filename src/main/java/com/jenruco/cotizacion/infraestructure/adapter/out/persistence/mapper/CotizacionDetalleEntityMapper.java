package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.CotizacionDetalle;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionDetalleEntity;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CotizacionDetalleEntityMapper {
    private final CotizacionEntityMapper cotizacionEntityMapper;
    private final ProductoEntityMapper productoEntityMapper;

    public CotizacionDetalleEntity toEntity(CotizacionDetalle model){
        if(model == null) return null;
        CotizacionDetalleEntity entity = new CotizacionDetalleEntity();
        entity.setId(model.getId());
        entity.setCotizacion(cotizacionEntityMapper.toEntity(model.getCotizacion()));
        entity.setProducto(productoEntityMapper.toEntity(model.getProducto()));
        entity.setCostoUnitario(model.getCostoUnitario());
        entity.setPvpUnitario(model.getPvpUnitario());
        entity.setCantidad(model.getCantidad());
        entity.setSubtotal(model.getSubtotal());
        entity.setEstado(model.getEstado());
        entity.setUsrCreacion(model.getUsrCreacion());
        entity.setUsrUltMod(model.getUsrUltMod());
        entity.setFeCreacion(model.getFeCreacion());
        entity.setFeUltMod(model.getFeUltMod());

        return entity;
    }
    
    public CotizacionDetalle toModel(CotizacionDetalleEntity entity) {
        if(entity == null) return null;
        CotizacionDetalle model = new CotizacionDetalle();
        model.setId(entity.getId());
        model.setCotizacion(cotizacionEntityMapper.toModel(entity.getCotizacion()));
        model.setProducto(productoEntityMapper.toModel(entity.getProducto()));
        model.setCostoUnitario(entity.getCostoUnitario());
        model.setPvpUnitario(entity.getPvpUnitario());
        model.setCantidad(entity.getCantidad());
        model.setSubtotal(entity.getSubtotal());
        model.setEstado(entity.getEstado());
        model.setUsrCreacion(entity.getUsrCreacion());
        model.setUsrUltMod(entity.getUsrUltMod());
        model.setFeCreacion(entity.getFeCreacion());
        model.setFeUltMod(entity.getFeUltMod());

        return model;
    }

    public List<CotizacionDetalleEntity> toEntityList(List<CotizacionDetalle> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toEntity)
                        .collect(Collectors.toList());
    }

    public List<CotizacionDetalle> toModelList(List<CotizacionDetalleEntity> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toModel)
                        .collect(Collectors.toList());
    }
}
