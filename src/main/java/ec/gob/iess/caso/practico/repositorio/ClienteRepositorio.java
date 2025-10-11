/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.repositorio;

import ec.gob.iess.caso.practico.entidad.ClienteEntidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

/**
 *
 * <b> Repositorio para acceder a los datos de la entidad ClienteEntidad. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 12:35:47 ]
 *          </p>
 */
@ApplicationScoped
public class ClienteRepositorio implements PanacheRepository<ClienteEntidad> {

    /**
     * <b> Método para buscar listado de clientes registrados.</b>
     *
     * <p>
     * [Author: ksanchez $, 09/10/2025 $]
     * </p>
     *
     * @return listado de clientes
     */
    public List<ClienteEntidad> listarClientes() {
        return listAll();
    }

    /**
     * <b> Método para buscar el registro de cliente por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param identificacion
     * @return datos de cliente
     */
    public Optional<ClienteEntidad> buscarPorIndentificacion(String identificacion) {
        return find("identificacion", identificacion).firstResultOptional();
    }

    /**
     * <b> Método para buscar el registro de cliente por id cliente.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param idCliente
     * @return datos de cliente
     */
    public Optional<ClienteEntidad> buscarPorId(Long idCliente) {
        return Optional.ofNullable(findById(idCliente));
    }

    /**
     * <b> Método para buscar la existencia de cliente por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param identificacion
     * @return existe
     */
    public boolean existeIdentificacion(String identificacion) {
        return count("identificacion = ?1", identificacion) > 0;
    }

}
