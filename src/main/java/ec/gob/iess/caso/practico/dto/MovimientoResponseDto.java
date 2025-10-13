/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoResponseDto {

    private Long id;
    private Instant fecha;
    private String tipoMovimiento;
    private BigDecimal valor;  // (+ depósito, - retiro)
    private BigDecimal saldo;  // saldo resultante
    private String numeroCuenta;

}
