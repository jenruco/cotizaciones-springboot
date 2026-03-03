package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.Producto;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.ProductoEntity;

@Component
public class ProductoEntityMapper {
    public ProductoEntity toEntity(Producto model) {
        if(model == null) return null;
        ProductoEntity entity = new ProductoEntity();
        entity.setId(model.getId());
        entity.setNombre(model.getNombre());
        entity.setCosto(model.getCosto());
        entity.setPvp(model.getPvp());
        entity.setEstado(model.getEstado());
        entity.setUsrCreacion(model.getUsrCreacion());
        entity.setUsrUltMod(model.getUsrUltMod());
        entity.setFeCreacion(model.getFeCreacion());
        entity.setFeUltMod(model.getFeUltMod());

        return entity;
    }

    public Producto toModel(ProductoEntity entity) {
        if(entity == null) return null;
        Producto model = new Producto();
        model.setId(entity.getId());
        model.setNombre(entity.getNombre());
        model.setCosto(entity.getCosto());
        model.setPvp(entity.getPvp());
        model.setEstado(entity.getEstado());
        model.setUsrCreacion(entity.getUsrCreacion());
        model.setUsrUltMod(entity.getUsrUltMod());
        model.setFeCreacion(entity.getFeCreacion());
        model.setFeUltMod(entity.getFeUltMod());

        return model;
    }
    public List<Producto> toModelList(List<ProductoEntity> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toModel)
                        .collect(Collectors.toList());
    }
}
