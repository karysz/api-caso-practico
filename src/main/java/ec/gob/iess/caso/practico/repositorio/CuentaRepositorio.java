/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.repositorio;

import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;

/**
 *
 * <b> Repositorio para acceder a los datos de la entidad CuentaEntidad. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 12:35:47 ]
 *          </p>
 */
@ApplicationScoped
public class CuentaRepositorio implements PanacheRepository<CuentaEntidad> {

    /**
     * <b> Método para buscar listado de cuentas registradas.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @return listado de cuentas
     */
    public List<CuentaEntidad> listarCuentas() {
        return listAll();
    }

    /**
     * <b> Método para buscar el registro de cuenta por número de cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param numeroCuenta
     * @return datos de cuenta
     */
    public Optional<CuentaEntidad> buscarPorCuenta(String numeroCuenta) {
        return find("numeroCuenta", numeroCuenta).firstResultOptional();
    }

    /**
     * <b> Método para contar si un id cliente posee alguna cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param idCliente
     * @return total cuentas
     */
    public long contarPorClienteId(Long idCliente) {
        return count("cliente.id = ?1", idCliente);
    }

    /**
     * <b> Método para buscar la existencia de número de cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param numeroCuenta
     * @return existe
     */
    public boolean existeNumeroCuenta(String numeroCuenta) {
        return count("numeroCuenta = ?1", numeroCuenta) > 0;
    }

    /**
     * <b> Método para buscar la existencia de número de cuenta de una identificacion de cliente.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param numeroCuenta
     * @param identificacionCliente
     * @return existe
     */
    public boolean existeCuentaCliente(String numeroCuenta, String identificacionCliente) {
        String query = "numeroCuenta = :numeroCuenta AND cliente.identificacion = :identificacionCliente";

        long count = count(query,
                Parameters.with("numeroCuenta", numeroCuenta)
                        .and("identificacionCliente", identificacionCliente));

        return count > 0;
    }

    /**
     * <b> Método para buscar la el número de cuenta de una identificación de cliente.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param numeroCuenta
     * @param identificacionCliente
     * @return
     */
    public Optional<CuentaEntidad> encontrarCuentaIdentificacion(
            String numeroCuenta,
            String identificacionCliente) {

        String query = "numeroCuenta = :numeroCuenta AND cliente.identificacion = :identificacionCliente";

        return find(query,
                Parameters.with("numeroCuenta", numeroCuenta)
                        .and("identificacionCliente", identificacionCliente))
                .firstResultOptional();
    }

}
