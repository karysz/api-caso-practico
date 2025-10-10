package ec.gob.iess.caso.practico.repositorio;

import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CuentaRepositorio implements PanacheRepository<CuentaEntidad> { }
