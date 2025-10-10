/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 *
 * <b> Clase entidad que representa tabla de movimiento. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@Entity
@Table(name = "movimiento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class MovimientoEntidad extends AuditoriaBaseEntidad {

    @Id
    @SequenceGenerator(name = "mov_seq_gen", sequenceName = "movimiento_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "mov_seq_gen")
    @Column(name = "id_movimiento")
    @EqualsAndHashCode.Include
    @ToString.Include
    private Long id;

    @Column(nullable = false)
    private Instant fecha = Instant.now();

    @Column(name = "tipo_movimiento", nullable = false, length = 20)
    private String tipoMovimiento; // DEPOSITO | RETIRO

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;  // (+ depósito, - retiro)

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal saldo;  // saldo resultante

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta")
    private CuentaEntidad cuenta;

}
