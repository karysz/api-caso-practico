/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 *
 * <b> DTO que representa los parámetros necesarios para procesar Request,
 * DTO usado para recibir el JSON en el body de una petición POST </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 22:47:19 ]
 *          </p>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteActualizaDTO {

    @NotBlank(message = "Identificación es obligatoria")
    @Size(min = 10, max = 10, message = "La identificación debe tener exactamente 10 caracteres")
    private String identificacion;

    private String direccion;

    private String telefono;

    @NotBlank(message = "Constraseña es obligatoria")
    private String contrasena;

    @Builder.Default @NotNull  private Boolean estado = Boolean.TRUE;

    private String usuarioCreacion;

    private String ipEquipo;

}
