/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoListadoResponseDto {

    private Instant fecha;            // Fecha
    private String cliente;           // nombre del cliente
    private String numeroCuenta;      // Numero Cuenta
    private String tipo;              // Tipo (de la cuenta)
    private BigDecimal saldoInicial;  // Saldo Inicial
    private Boolean estado;           // Estado (de la cuenta)
    private BigDecimal movimiento;    // Movimiento (valor, + depósito / - retiro)
    private BigDecimal saldoDisponible; // Saldo (post movimiento)

}
