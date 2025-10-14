/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.excepcion;

public class BusinessException extends RuntimeException {
    private final int status;

    /** Mantiene compatibilidad: si solo pasas mensaje, usa 400 por defecto */
    public BusinessException(String message) {
        super(message);
        this.status = 400;
    }

    /** Nuevo: permite especificar el HTTP status (p.ej., 409) */
    public BusinessException(String message, int status) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }


}
