package ec.gob.iess.caso.practico.repositorio;

import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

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




    // MovimientoRepositorio.java
    public Optional<MovimientoEntidad> ultimoPorCuenta(Long idCuenta) {
        return find("cuenta.id = ?1 order by fecha desc, id desc", idCuenta)
                .firstResultOptional();
    }


}
