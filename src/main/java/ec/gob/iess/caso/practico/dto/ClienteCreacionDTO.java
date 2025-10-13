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
public class ClienteCreacionDTO {

    @NotBlank(message = "Nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "Género es obligatorio")
    private String genero;

    @NotNull(message = "Edad es obligatorio")
    private Integer edad;

    @NotBlank(message = "Identificación es obligatoria")
    private String identificacion;

    @NotBlank(message = "Dirección es obligatoria")
    private String direccion;

    @NotBlank(message = "Teléfono es obligatoria")
    private String telefono;

    @NotBlank(message = "Contraseña es obligatoria")
    private String contrasena;

    @Builder.Default @NotNull  private Boolean estado = Boolean.TRUE;

    @NotBlank(message = "Usuario es obligatoria")
    private String usuarioCreacion;

    @NotBlank(message = "Ip es obligatoria")
    private String ipEquipo;

}
