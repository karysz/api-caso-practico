/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

/**
 *
 * <b> DTO que representa los parámetros necesarios para procesar Request,
 * DTO usado para recibir el JSON en el body de una petición POST </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 16:47:19 ]
 *          </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoCreacionDTO {

    @NotBlank(message = "Número cuenta es obligatorio")
    private String numeroCuenta;

    @NotBlank(message = "Tipo movimiento es obligatorio")
    @Pattern(regexp = "DEPOSITO|RETIRO",
            message = "tipoMovimiento debe ser DEPOSITO o RETIRO")
    private String tipoMovimiento;

    @NotNull @DecimalMin("0.01")
    private BigDecimal valor;

    @NotBlank(message = "Usuario creación es obligatorio")
    private String usuarioCreacion;

    @NotBlank(message = "Ip equipo es obligatorio")
    private String ipEquipo;

}
