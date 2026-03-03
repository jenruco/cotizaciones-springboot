package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.Cotizacion;
import com.jenruco.cotizacion.domain.model.CotizacionDetalle;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionDetalleEntity;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.CotizacionEntity;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CotizacionEntityMapper {
    private final ClienteEntityMapper clienteEntityMapper;
    private final ProductoEntityMapper productoEntityMapper;

    public CotizacionEntity toEntity(Cotizacion model) {
        if(model == null) return null;
        CotizacionEntity entity = new CotizacionEntity();
        entity.setId(model.getId());
        entity.setCliente(clienteEntityMapper.toEntity(model.getCliente()));
        entity.setCodigo(model.getCodigo());
        entity.setTotalPvp(model.getTotalPvp());
        entity.setTotalCosto(model.getTotalCosto());
        entity.setRentabilidad(model.getRentabilidad());
        entity.setEstado(model.getEstado());
        entity.setUsrCreacion(model.getUsrCreacion());
        entity.setUsrUltMod(model.getUsrUltMod());
        entity.setFeCreacion(model.getFeCreacion());
        entity.setFeUltMod(model.getFeUltMod());

        return entity;
    }
    public Cotizacion toModel(CotizacionEntity entity) {
        if(entity == null) return null;
        Cotizacion model = new Cotizacion();
        model.setId(entity.getId());
        model.setCliente(clienteEntityMapper.toModel(entity.getCliente()));
        model.setCodigo(entity.getCodigo());
        model.setTotalPvp(entity.getTotalPvp());
        model.setTotalCosto(entity.getTotalCosto());
        model.setRentabilidad(entity.getRentabilidad());
        model.setEstado(entity.getEstado());
        model.setDetalles(toModelListDet(entity.getDetalles()));
        model.setUsrCreacion(entity.getUsrCreacion());
        model.setUsrUltMod(entity.getUsrUltMod());
        model.setFeCreacion(entity.getFeCreacion());
        model.setFeUltMod(entity.getFeUltMod());

        return model;
    }
    public List<Cotizacion> toModelList(List<CotizacionEntity> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toModel)
                        .collect(Collectors.toList());
    }


    public CotizacionDetalle toModelDet(CotizacionDetalleEntity entity) {
        if(entity == null) return null;
        CotizacionDetalle model = new CotizacionDetalle();
        model.setId(entity.getId());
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

    public List<CotizacionDetalle> toModelListDet(List<CotizacionDetalleEntity> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toModelDet)
                        .collect(Collectors.toList());
    }
}
