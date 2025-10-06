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
 * <b> Clase entidad que representa tabla de cliente. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@Entity
@Table(name = "cuenta", schema = "devkspractica")
public class CuentaEntidad extends PanacheEntity {

    @Column(name = "numero_cuenta", unique = true, nullable = false, length = 50)
    public String numeroCuenta;

    @Column(length = 50, name = "tipo")
    public String tipoCuenta;

    @Column(nullable = false, precision = 18, scale = 2, name = "saldo_inicial")
    public BigDecimal saldoInicialCuenta = BigDecimal.ZERO;

    @Column(name = "estado")
    public Boolean estadoCuenta = true;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_cliente")
    public ClienteEntidad clienteEntidad;

    @Column(name = "fec_registro")
    public OffsetDateTime fechaRegistro;

    @Column(name = "fec_actualizacion")
    public OffsetDateTime fechaActualizacion;

    @PrePersist
    void onCreate() { this.fechaRegistro = OffsetDateTime.now(); }

    @PreUpdate
    void onUpdate() { this.fechaActualizacion = OffsetDateTime.now(); }

}
