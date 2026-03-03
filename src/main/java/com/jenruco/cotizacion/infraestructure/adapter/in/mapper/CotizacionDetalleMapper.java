package com.jenruco.cotizacion.infraestructure.adapter.in.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.CotizacionDetalle;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.CotizacionDetalleResDto;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CotizacionDetalleMapper {
    private final ProductoMapper productoMapper;

    public CotizacionDetalleResDto toDto(CotizacionDetalle entity) {
        if(entity == null) return null;
        CotizacionDetalleResDto dto = new CotizacionDetalleResDto();
        dto.setId(entity.getId());
        dto.setProducto(productoMapper.toDto(entity.getProducto()));
        dto.setCostoUnitario(entity.getCostoUnitario());
        dto.setPvpUnitario(entity.getPvpUnitario());
        dto.setCantidad(entity.getCantidad());
        dto.setSubtotal(entity.getSubtotal());
        dto.setEstado(entity.getEstado());

        return dto;
    }
    
    public List<CotizacionDetalleResDto> toDtoList(List<CotizacionDetalle> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toDto)
                        .collect(Collectors.toList());
    }
}
