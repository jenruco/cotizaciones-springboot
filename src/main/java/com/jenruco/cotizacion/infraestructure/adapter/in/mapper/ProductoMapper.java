package com.jenruco.cotizacion.infraestructure.adapter.in.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.Producto;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ProductoResDto;

@Component
public class ProductoMapper {
    public ProductoResDto toDto(Producto entity){
        if(entity == null) return null;
        ProductoResDto dto = new ProductoResDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setCosto(entity.getCosto());
        dto.setPvp(entity.getPvp());
        dto.setEstado(entity.getEstado());

        return dto;
    }
    public List<ProductoResDto> toDtoList(List<Producto> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toDto)
                        .collect(Collectors.toList());
    }
}
