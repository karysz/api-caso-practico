/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.excepcion;

import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * <b> Clase responsable de capturar y manejar las excepciones generadas
 *  cuando un recurso solicitado no existe o la URL no coincide con ningún endpoint registrado,
 *  retornando una respuesta estandarizada del ApiResponse con código HTTP 404.</b>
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
public class NotFoundMapper implements ExceptionMapper<jakarta.ws.rs.NotFoundException> {
    @Override
    public Response toResponse(jakarta.ws.rs.NotFoundException ex) {
        return Response.status(Response.Status.NOT_FOUND)
                .entity(ApiResponse.error("Recurso no encontrado"))
                .build();
    }
}
