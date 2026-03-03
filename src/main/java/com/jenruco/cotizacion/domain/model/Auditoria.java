package com.jenruco.cotizacion.domain.model;

import java.time.LocalDateTime;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public class Auditoria {
    private String usrCreacion;
    private LocalDateTime feCreacion;
    private String usrUltMod;
    private LocalDateTime feUltMod;
}
