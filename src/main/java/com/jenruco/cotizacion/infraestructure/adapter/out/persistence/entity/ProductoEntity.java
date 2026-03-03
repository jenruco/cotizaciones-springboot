package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductoEntity extends AuditoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false)
    private BigDecimal costo;

    @Column(nullable = false)
    private BigDecimal pvp;
    
    @Column(length = 1)
    private String estado;

    @PrePersist
    protected void onCreate() {
        if(estado == null) {
            estado = "A";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        if(estado == null) {
            estado = "A";
        }
    }
}
