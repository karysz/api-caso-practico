/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.repositorio;

import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;
import java.time.Instant;
import java.util.List;

@ApplicationScoped
public class MovimientoRepositorio implements PanacheRepository<MovimientoEntidad> {

    /**
     * <b> Método para contar si un id cliente tiene movimientos en cualquiera de sus cuentas.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param idCliente
     * @return total movimientos
     */
    public boolean existePorCliente(Long idCliente) {
        return count("cuenta.cliente.id = ?1", idCliente) > 0;
    }

    /**
     * <b> Método para contar si un id cuenta tiene movimientos de su cuentas.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param idCuenta
     * @return total movimientos
     */
    public boolean existePorCuenta(Long idCuenta) {
        return count("cuenta.id = ?1", idCuenta) > 0;
    }

    /**
     * <b> Método para obtener listado de movimientos por identificación del cliente y fecha desde y hasta.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param desde fecha
     * @param hasta fecha
     * @param identificacionCliente
     * @return listado movimientos
     */
    public List<MovimientoEntidad> buscarPorFechasYcliente(Instant desde, Instant hasta, String identificacionCliente) {
        String jpql =
                "select m from MovimientoEntidad m " +
                        " join fetch m.cuenta c " +
                        " join fetch c.cliente cli " +
                        " where m.fecha between :desde and :hasta " +
                        "   and cli.identificacion = :identificacion " +
                        " order by m.fecha desc";

        return getEntityManager().createQuery(jpql, MovimientoEntidad.class)
                .setParameter("desde", desde)
                .setParameter("hasta", hasta)
                .setParameter("identificacion", identificacionCliente)
                .getResultList();
    }

    /**
     * <b> Método para buscar listado de movimientos registrados.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @return listado de movimientos
     */
    public List<MovimientoEntidad> listarMovimientos() {
        return listAll();
    }

    /**
     * <b> Método para buscar último movimiento por id de la cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param idCuenta
     * @return movimiento
     */
    public Optional<MovimientoEntidad> ultimoPorCuenta(Long idCuenta) {
        return find("cuenta.id = ?1 order by fecha desc, id desc", idCuenta)
                .firstResultOptional();
    }

}
