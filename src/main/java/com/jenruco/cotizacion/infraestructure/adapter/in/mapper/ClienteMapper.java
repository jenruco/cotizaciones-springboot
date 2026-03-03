package com.jenruco.cotizacion.infraestructure.adapter.in.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.jenruco.cotizacion.domain.model.Cliente;
import com.jenruco.cotizacion.infraestructure.adapter.in.controller.dto.response.ClienteResDto;

@Component
public class ClienteMapper {
    public ClienteResDto toDto(Cliente entity) {
        if(entity == null) return null;
        ClienteResDto dto = new ClienteResDto();
        dto.setId(entity.getId());
        dto.setRuc(entity.getRuc());
        dto.setNombre(entity.getNombre());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setEstado(entity.getEstado());

        return dto;
    }
    
    public List<ClienteResDto> toDtoList(List<Cliente> entities) {
        if(entities == null) return List.of();
        return entities.stream().map(this::toDto)
                        .collect(Collectors.toList());
    }
}
