/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

/**
 *
 * <b> Clase base para auditoría de entidades con campos comunes: fechaCreacion, usuarioCreacion, ipEquipo,
 *  * que las entidades hijas heredan automáticamente. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@MappedSuperclass
@Getter
@Setter
@NoArgsConstructor
public abstract class AuditoriaBaseEntidad {

    @Column(name = "fecha_creacion", nullable = false)
    private Instant fechaCreacion = Instant.now();

    @Column(name = "usuario_creacion", length = 60)
    private String usuarioCreacion;

    @Column(name = "ip_equipo", length = 60)
    private String ipEquipo;

    @PrePersist
    protected void onCreate() {
        if (fechaCreacion == null) {
            fechaCreacion = Instant.now();
        }
    }

}
