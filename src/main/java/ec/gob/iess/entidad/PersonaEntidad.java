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
 * <b> Clase entidad que representa tabla de persona. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 05 oct 2025 - 17:26:47 ]
 *          </p>
 */
@Entity
@Table(name = "persona", schema = "devkspractica")
public class PersonaEntidad extends PanacheEntity {


    @Column(nullable = false, length = 200, name = "nombre")
    public String nombrePersona;

    @Column(length = 20, name = "genero")
    public String generoPersona;

    @Column(name = "edad")
    public Integer edadPersona;

    @Column(unique = true, nullable = false, length = 50, name = "identificacion")
    public String identificacionPersona;

    @Column(length = 300, name = "direccion")
    public String direccionPersona;

    @Column(length = 20, name = "telefono")
    public String telefonoPersona;

    @Column(name = "fec_creacion")
    public OffsetDateTime fechaRegistro;

    @Column(name = "fec_actualizacion")
    public OffsetDateTime fechaActualizacion;

    @PrePersist
    void onCreate() { this.fechaRegistro = OffsetDateTime.now(); }

    @PreUpdate
    void onUpdate() { this.fechaActualizacion = OffsetDateTime.now(); }

}
