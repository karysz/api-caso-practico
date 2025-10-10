package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import ec.gob.iess.caso.practico.excepcion.BusinessException;
import ec.gob.iess.caso.practico.repositorio.CuentaRepositorio;
import ec.gob.iess.caso.practico.repositorio.MovimientoRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MovimientoServicio {

    @Inject MovimientoRepositorio repo;
    @Inject CuentaRepositorio cuentaRepo;

    public List<MovimientoEntidad> listar(){ return repo.listAll(); }
    public MovimientoEntidad obtener(Long id){ return repo.findById(id); }

    // MovimientoServicio.java
    @Transactional
    public MovimientoEntidad registrar(Long idCuenta, String tipoMovimiento,
                                       BigDecimal montoPositivo,
                                       String usuarioCreacion, String ipEquipo) {
        CuentaEntidad cuenta = cuentaRepo.findById(idCuenta);
        if (cuenta == null) throw new BusinessException("Cuenta no encontrada");

        BigDecimal saldoAnterior = cuenta.getSaldoInicial();

        Optional<MovimientoEntidad> ultimoOpt = repo.ultimoPorCuenta(idCuenta);
        if (ultimoOpt.isPresent()) {
            saldoAnterior = ultimoOpt.get().getSaldo();
        }

        BigDecimal valorMovimiento = "DEPOSITO".equalsIgnoreCase(tipoMovimiento)
                ? montoPositivo
                : montoPositivo.negate(); // RETIRO

        if ("RETIRO".equalsIgnoreCase(tipoMovimiento)
                && saldoAnterior.compareTo(montoPositivo) < 0) {
            throw new BusinessException("Saldo no disponible");
        }

        BigDecimal saldoResultante = saldoAnterior.add(valorMovimiento );

        MovimientoEntidad m = new MovimientoEntidad();
        m.setCuenta(cuenta);
        m.setTipoMovimiento(tipoMovimiento.toUpperCase());
        m.setValor(valorMovimiento );
        m.setSaldo(saldoResultante);
        m.setUsuarioCreacion(usuarioCreacion);
        m.setIpEquipo(ipEquipo);
        repo.persist(m);
        return m;
    }

}
