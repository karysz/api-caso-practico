package ec.gob.iess.caso.practico.repositorio;

import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class MovimientoRepositorio implements PanacheRepository<MovimientoEntidad> {

    // MovimientoRepositorio.java
    public Optional<MovimientoEntidad> ultimoPorCuenta(Long idCuenta) {
        return find("cuenta.id = ?1 order by fecha desc, id desc", idCuenta)
                .firstResultOptional();
    }


}
