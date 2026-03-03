package com.jenruco.cotizacion.infraestructure.adapter.out.persistence.entity;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cotizacion")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CotizacionEntity extends AuditoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;

    @Column(nullable = false, length = 50, unique = true)
    private String codigo;

    @Column(name = "total_pvp")
    private BigDecimal totalPvp;

    @Column(name = "total_costo")
    private BigDecimal totalCosto;
    private BigDecimal rentabilidad;

    @Column(length = 1)
    private String estado;

    @OneToMany(
        mappedBy = "cotizacion",
        cascade = CascadeType.ALL,
        fetch = FetchType.LAZY
    )
    private List<CotizacionDetalleEntity> detalles;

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
