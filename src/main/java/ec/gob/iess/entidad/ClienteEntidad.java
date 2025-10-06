/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.entidad;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import java.time.OffsetDateTime;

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
@Table(name = "cliente", schema = "devkspractica")
public class ClienteEntidad extends PanacheEntity {

    @Column(name = "contrasena", nullable = false)
    public String contrasenaCliente;

    @Column(name = "estado")
    public Boolean estadoCliente = true;

    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "id_persona", referencedColumnName = "id")
    public PersonaEntidad personaEntidad;

    @Column(name = "fec_registro")
    public OffsetDateTime fechaRegistro;

    @Column(name = "fec_actualizacion")
    public OffsetDateTime fechaActualizacion;

    @PrePersist
    void onCreate() { this.fechaRegistro = OffsetDateTime.now(); }

    @PreUpdate
    void onUpdate() { this.fechaActualizacion = OffsetDateTime.now(); }

}
