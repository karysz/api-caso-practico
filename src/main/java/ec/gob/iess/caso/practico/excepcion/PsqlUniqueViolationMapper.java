/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.excepcion;

import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Manejador global para errores de violación de unicidad (PostgreSQL SQLState 23505).
 * Devuelve 409 CONFLICT con un mensaje legible en lugar de 500.
 */
@Provider
@Produces(MediaType.APPLICATION_JSON)
public class PsqlUniqueViolationMapper implements ExceptionMapper<jakarta.persistence.PersistenceException> {
    @Override
    public Response toResponse(jakarta.persistence.PersistenceException ex) {
        Throwable root = ex.getCause();
        while (root != null && root.getCause() != null) root = root.getCause();

        String msg = "Error de base de datos";
        // PostgreSQL duplicate key
        if (root instanceof org.postgresql.util.PSQLException psqle &&
                "23505".equals(psqle.getSQLState())) {
            msg = "Registro duplicado: " + psqle.getServerErrorMessage().getDetail(); // opcional
            return Response.status(Response.Status.CONFLICT)
                    .entity(ApiResponse.error(msg))
                    .build();
        }
        // Deja pasar para que lo maneje RuntimeExceptionMapper
        throw ex;
    }
}

