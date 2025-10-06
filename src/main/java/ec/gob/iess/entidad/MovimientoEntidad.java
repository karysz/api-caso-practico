/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.entidad;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

/**
 *
 * <b> Clase entidad que representa tabla de movimientos. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@Entity
@Table(name = "movimiento", schema = "devkspractica")
public class MovimientoEntidad extends PanacheEntity {

    @Column(name = "fecha")
    public OffsetDateTime fechaMovimiento = OffsetDateTime.now();

    @Column(name = "tipo_movimiento", length = 20)
    public String tipoMovimiento;

    @Column(nullable = false, precision = 18, scale = 2, name = "valor")
    public BigDecimal valorMovimiento;

    @Column(nullable = false, precision = 18, scale = 2, name = "saldo")
    public BigDecimal saldoMovimiento;

    @Column(length = 500, name = "descripcion")
    public String descripcionMovimiento;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_cuenta")
    public CuentaEntidad cuentaEntidad;

    @Column(name = "fec_registro")
    public OffsetDateTime fechaRegistro;

    @Column(name = "fec_actualizacion")
    public OffsetDateTime fechaActualizacion;

    @PrePersist
    void onCreate() { this.fechaRegistro = OffsetDateTime.now(); }

    @PreUpdate
    void onUpdate() { this.fechaActualizacion = OffsetDateTime.now(); }

}
