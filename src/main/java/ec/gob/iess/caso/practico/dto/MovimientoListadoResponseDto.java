/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * <b> DTO que representa los parámetros necesarios para procesar Response
 * listado moviento </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 17:08:00 ]
 *          </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoListadoResponseDto {

    private Instant fecha;
    private String nombreCliente;
    private String numeroCuenta;
    private String tipoCuenta;
    private BigDecimal saldoInicial;
    private Boolean estadoCuenta;
    private BigDecimal movimiento;      // Movimiento (valor, + depósito / - retiro)
    private BigDecimal saldoDisponible; // Saldo (post movimiento)

}
