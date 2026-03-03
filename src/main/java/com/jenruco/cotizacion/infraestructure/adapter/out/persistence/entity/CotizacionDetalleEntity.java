package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cotizacion_detalle")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CotizacionDetalleEntity extends AuditoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cotizacion_id", nullable = false)
    private CotizacionEntity cotizacion;

    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private ProductoEntity producto;

    @Column(name = "costo_unitario", nullable = false)
    private BigDecimal costoUnitario;

    @Column(name = "pvp_unitario", nullable = false)
	private BigDecimal pvpUnitario;

    @Column(nullable = false)
    private BigDecimal cantidad;
    private BigDecimal subtotal;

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
