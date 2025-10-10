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
public class ClienteCreateDTO {

    @NotBlank(message = "Nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "Género es obligatorio")
    private String genero;

    @NotNull(message = "Edad es obligatorio")
    private Integer edad;

    @NotBlank
    private String identificacion;

    private String direccion;

    private String telefono;

    @NotBlank
    private String contrasena;

    @Builder.Default @NotNull  private Boolean estado = Boolean.TRUE;

    private String usuarioCreacion;

    private String ipEquipo;

}
