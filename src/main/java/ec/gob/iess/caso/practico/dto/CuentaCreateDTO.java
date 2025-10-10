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
public class CuentaCreateDTO {

    @NotBlank private String numeroCuenta;

    @NotBlank(message = "Tipo cuenta es obligatorio")
    @Pattern(regexp = "AHORRO|CORRIENTE",
            message = "tipoCuenta debe ser AHORRO o CORRIENTE")
    private String tipoCuenta;

    @NotNull
    private BigDecimal saldoInicial;

    @Builder.Default @NotNull private Boolean estado = Boolean.TRUE;

    @NotNull
    private Long idCliente;

    private String usuarioCreacion;

    private String ipEquipo;

}