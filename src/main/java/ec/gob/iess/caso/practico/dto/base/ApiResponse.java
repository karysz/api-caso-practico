/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.dto.base;

import org.eclipse.microprofile.openapi.annotations.media.Schema;
import java.time.Instant;

@Schema(description = "Envoltorio estándar de respuestas")
public class ApiResponse<T> {
    @Schema(example = "OK", description = "OK o ERROR")
    public String estado;
    @Schema(example = "Operación exitosa")
    public String mensaje;
    public T data;
    public Instant timestamp = Instant.now();

    public static <T> ApiResponse<T> ok(T data, String mensaje) {
        var r = new ApiResponse<T>();
        r.estado = "OK"; r.mensaje = mensaje; r.data = data;
        return r;
    }
    public static <T> ApiResponse<T> error(String mensaje) {
        var r = new ApiResponse<T>();
        r.estado = "ERROR"; r.mensaje = mensaje;
        return r;
    }
}
