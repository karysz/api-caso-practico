/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.entidad;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

/**
 *
 * <b> Clase entidad que representa tabla de cliente. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@Entity
@Table(name = "cliente")
@PrimaryKeyJoinColumn(name = "id_cliente", referencedColumnName = "id_persona")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(callSuper = true, onlyExplicitlyIncluded = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class ClienteEntidad extends PersonaEntidad {

    @Column(
            name = "cliente_uid",
            nullable = false,
            unique = true,
            updatable = false,
            insertable = false,
            columnDefinition = "uuid"
    )
    private UUID clienteUid;

    @Column(nullable = false, length = 120)
    private String contrasena;

    @Column(nullable = false)
    private Boolean estado = Boolean.TRUE;

}
