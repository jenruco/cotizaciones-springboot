package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public class AuditoriaEntity {

    @Column(name="usr_creacion", nullable = false, length = 50)
    private String usrCreacion;

    @Column(name="fe_creacion", nullable = false)
    private LocalDateTime feCreacion;

    @Column(name="usr_ult_mod", length = 50)
    private String usrUltMod;

    @Column(name="fe_ult_mod")
    private LocalDateTime feUltMod;
}
