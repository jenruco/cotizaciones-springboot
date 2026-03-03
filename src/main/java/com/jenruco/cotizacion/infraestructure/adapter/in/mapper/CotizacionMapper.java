package com.jenruco.cotizacion.infraestructure.adapter.in.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.Cotizacion;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.CotizacionResDto;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CotizacionMapper {
    private final ClienteMapper clienteMapper;
    private final CotizacionDetalleMapper cotizacionDetalleMapper;

    public CotizacionResDto toDto(Cotizacion entity) {
        if(entity == null) return null;
        CotizacionResDto dto = new CotizacionResDto();
        dto.setId(entity.getId());
        dto.setCliente(clienteMapper.toDto(entity.getCliente()));
        dto.setCodigo(entity.getCodigo());
        dto.setTotalPvp(entity.getTotalPvp());
        dto.setTotalCosto(entity.getTotalCosto());
        dto.setRentabilidad(entity.getRentabilidad());
        dto.setEstado(entity.getEstado());
        dto.setDetalles(cotizacionDetalleMapper.toDtoList(entity.getDetalles()));

        return dto;
    }
    
    public List<CotizacionResDto> toDtoList(List<Cotizacion> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toDto)
                        .collect(Collectors.toList());
    }
}
