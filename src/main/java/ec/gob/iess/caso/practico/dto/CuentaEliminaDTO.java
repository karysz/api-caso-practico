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

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaEliminaDTO {

    @NotBlank(message = "Indetifición cliente es obligatorio")
    private String identificacionCliente;

    @NotBlank(message = "Número cuenta obligatorio")
    private String numeroCuenta;

}
