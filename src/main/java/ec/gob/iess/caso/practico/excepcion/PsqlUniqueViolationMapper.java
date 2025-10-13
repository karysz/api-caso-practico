/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.excepcion;

import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Manejador global para errores de violación de unicidad (PostgreSQL SQLState 23505).
 * Devuelve 409 CONFLICT con un mensaje legible en lugar de 500.
 */
@Provider
public class PsqlUniqueViolationMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {
        // Busca si la cadena de errores contiene el código SQLState 23505
        Throwable cause = ex;
        while (cause != null) {
            if (cause.getMessage() != null && cause.getMessage().contains("23505")) {
                return Response.status(Response.Status.CONFLICT)
                        .type(MediaType.APPLICATION_JSON)
                        .entity(ApiResponse.error("Registro duplicado o ya existente"))
                        .build();
            }
            cause = cause.getCause();
        }

        // Si no es 23505, lo maneja el mapper genérico
        return Response.serverError()
                .type(MediaType.APPLICATION_JSON)
                .entity(ApiResponse.error("Error inesperado: " + ex.getMessage()))
                .build();
    }
}
