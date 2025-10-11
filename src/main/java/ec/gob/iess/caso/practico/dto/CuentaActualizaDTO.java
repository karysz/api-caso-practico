/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaActualizaDTO {

    @NotBlank(message = "Indetifición cliente es obligatorio")
    private String identificacionCliente;

    @NotBlank(message = "Número cuenta obligatorio")
    private String numeroCuenta;

    private BigDecimal saldoInicial;

    @Builder.Default
    private Boolean estado = Boolean.TRUE;

    private String usuarioCreacion;

    private String ipEquipo;

}
