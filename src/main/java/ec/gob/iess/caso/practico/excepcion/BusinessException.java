/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.excepcion;

/**
 * <b> Clase para el manejo de los errores de negocio con código HTTP específico.</b>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 14 oct 2025 - 09:40:47 ]
 *          </p>
 */
public class BusinessException extends RuntimeException {

    private final int status;

    /**
     * <b> Método para mantener compatibilidad, si se recibe solo mensaje
     * se pasa 400 por defecto.</b>
     *
     * <p>
     * [Author: ksanchez $, 09/10/2025 $]
     * </p>
     *
     * @param message mensaje
     */
    public BusinessException(String message) {
        super(message);
        this.status = 400;
    }

    /**
     * <b> Método para especificar el HTTP status
     * como 409.</b>
     *
     * <p>
     * [Author: ksanchez $, 09/10/2025 $]
     * </p>
     *
     * @param message mensaje
     * @param status estado
     */
    public BusinessException(String message, int status) {
        super(message);
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

}
