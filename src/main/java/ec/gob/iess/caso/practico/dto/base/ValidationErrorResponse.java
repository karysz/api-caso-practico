/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto.base;

import org.eclipse.microprofile.openapi.annotations.media.Schema;
import java.util.Map;

@Schema(description = "Respuesta para errores de validación")
public class ValidationErrorResponse extends ApiResponse<Void> {
    @Schema(description = "Mapa campo -> mensaje de error")
    public Map<String, String> errores;

    public static ValidationErrorResponse of(Map<String, String> errores, String mensaje) {
        var r = new ValidationErrorResponse();
        r.estado = "ERROR";
        r.mensaje = mensaje;
        r.errores = errores;
        return r;
    }
}
