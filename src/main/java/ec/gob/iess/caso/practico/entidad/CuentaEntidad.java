/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.entidad;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 *
 * <b> Clase entidad que representa tabla de cuenta. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@Entity
@Table(name = "cuenta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
public class CuentaEntidad extends AuditoriaBaseEntidad {

    @Id
    @SequenceGenerator(name = "cuenta_seq_gen", sequenceName = "cuenta_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "cuenta_seq_gen")
    @EqualsAndHashCode.Include
    @ToString.Include
    @Column(name = "id_cuenta")
    private Long id;

    @Column(name = "numero_cuenta", nullable = false, unique = true, length = 30)
    private String numeroCuenta;

    @Column(name = "tipo_cuenta", nullable = false, length = 20)
    private String tipoCuenta; // AHORRO | CORRIENTE

    @Column(name = "saldo_inicial", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoInicial;

    @Column(nullable = false)
    private Boolean estado = Boolean.TRUE;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private ClienteEntidad cliente;

}
