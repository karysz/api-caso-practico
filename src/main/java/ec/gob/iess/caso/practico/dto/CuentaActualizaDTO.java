/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
 *          [Author: ksanchez , Date: 13 oct 2025 - 22:47:19 ]
 *          </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaActualizaDTO {

    @NotBlank(message = "Indetifición cliente es obligatorio")
    private String identificacionCliente;

    @NotBlank(message = "Número cuenta obligatorio")
    private String numeroCuenta;

    @NotNull(message = "Saldo incial es obligatorio")
    private BigDecimal saldoInicial;

    @Builder.Default
    private Boolean estado = Boolean.TRUE;

    @NotBlank(message = "Usuario creación obligatorio")
    private String usuarioCreacion;

    @NotBlank(message = "Ip Equipo obligatorio")
    private String ipEquipo;

}
