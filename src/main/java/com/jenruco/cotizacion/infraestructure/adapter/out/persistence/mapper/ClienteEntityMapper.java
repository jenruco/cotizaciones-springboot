package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.Cliente;
import com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity.ClienteEntity;

@Component
public class ClienteEntityMapper {
    public ClienteEntity toEntity(Cliente model) {
        if(model == null) return null;
        ClienteEntity entity = new ClienteEntity();
        entity.setId(model.getId());
        entity.setRuc(model.getRuc());
        entity.setNombre(model.getNombre());
        entity.setEmail(model.getEmail());
        entity.setTelefono(model.getTelefono());
        entity.setEstado(model.getEstado());
        entity.setUsrCreacion(model.getUsrCreacion());
        entity.setUsrUltMod(model.getUsrUltMod());
        entity.setFeCreacion(model.getFeCreacion());
        entity.setFeUltMod(model.getFeUltMod());
        return entity;
    }
    
    public Cliente toModel(ClienteEntity entity) {
        if(entity == null) return null;
        Cliente model = new Cliente();
        model.setId(entity.getId());
        model.setRuc(entity.getRuc());
        model.setNombre(entity.getNombre());
        model.setEmail(entity.getEmail());
        model.setTelefono(entity.getTelefono());
        model.setEstado(entity.getEstado());
        model.setUsrCreacion(entity.getUsrCreacion());
        model.setUsrUltMod(entity.getUsrUltMod());
        model.setFeCreacion(entity.getFeCreacion());
        model.setFeUltMod(entity.getFeUltMod());
        return model;
    }
    
    public List<Cliente> toModelList(List<ClienteEntity> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toModel)
                        .collect(Collectors.toList());
    }
}
