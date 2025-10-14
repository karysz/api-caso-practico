/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.excepcion;

import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * <b> Clase responsable de manejar las violaciones de restricciones declaradas con
 *  anotaciones como NotNull, NotBlank, Size en una respuesta JSON estandarizada
 *  del ApiResponse.</b>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 14 oct 2025 - 09:40:47 ]
 *          </p>
 */
@Provider
@Produces(MediaType.APPLICATION_JSON)
public class ConstraintViolationMapper implements ExceptionMapper<jakarta.validation.ConstraintViolationException> {
    @Override
    public Response toResponse(ConstraintViolationException ex) {
        // Puedes armar un mensaje legible
        String msg = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .sorted()
                .collect(java.util.stream.Collectors.joining("; "));
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(ApiResponse.error(msg))
                .build();
    }
}

