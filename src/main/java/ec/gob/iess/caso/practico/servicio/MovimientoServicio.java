/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.dto.*;
import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import ec.gob.iess.caso.practico.excepcion.BusinessException;
import ec.gob.iess.caso.practico.repositorio.CuentaRepositorio;
import ec.gob.iess.caso.practico.repositorio.MovimientoRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class MovimientoServicio {

    private static final Logger log = LoggerFactory.getLogger(CuentaServicio.class);

    @Inject
    MovimientoRepositorio movimientoRepositorio;
    @Inject
    CuentaRepositorio cuentaRepositorio;

    private static final ZoneId ZONA_REPORTE = ZoneOffset.UTC;

    /**
     * <b> Método para obtener listado de movimientos por identificación del cliente y fecha desde y hasta.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param requestConsulta
     * @return listado de movimientos
     */
    public List<MovimientoListadoResponseDto> listarMovimientosFecha(MovimientoConsultaDto requestConsulta) {
        if (requestConsulta.getDesde() == null || requestConsulta.getHasta() == null || requestConsulta.getIdentificacionCliente() == null) {
            throw new IllegalArgumentException("Campos requeridos: desde, hasta, identificacionCliente");
        }

        // Normalización si rango viene invertido
        var desdeFecha = requestConsulta.getDesde();
        var hastaFecha = requestConsulta.getHasta();
        if (desdeFecha.isAfter(hastaFecha)) {
            var tmp = desdeFecha;
            desdeFecha = hastaFecha;
            hastaFecha = tmp;
        }

        var desde = desdeFecha.atStartOfDay(ZONA_REPORTE).toInstant();
        var hasta = hastaFecha.plusDays(1).atStartOfDay(ZONA_REPORTE).toInstant().minusNanos(1);

        List<MovimientoEntidad>  datos = movimientoRepositorio.buscarPorFechasYcliente(desde, hasta, requestConsulta.getIdentificacionCliente());

        return datos.stream().map(this::mapearDtoListadoMovimiento).toList();
    }

    /**
     * <b> Método para el registro de un nuevo movimiento.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param movimientoRequest
     * @return respuesta registro
     */
    @Transactional
    public MovimientoResponseDto crearMovimiento(MovimientoCreacionDTO movimientoRequest) {
        try {

            CuentaEntidad resultado = cuentaRepositorio.buscarPorCuenta(movimientoRequest.getNumeroCuenta())
                    .orElseThrow(() -> new RuntimeException("No se encuentra información de la cuenta."));

            BigDecimal saldoAnterior = resultado.getSaldoInicial();

            Optional<MovimientoEntidad> ultimoOpt = movimientoRepositorio.ultimoPorCuenta(resultado.getId());
            if (ultimoOpt.isPresent()) {
                saldoAnterior = ultimoOpt.get().getSaldo();
            }

            BigDecimal valorMovimiento = "DEPOSITO".equalsIgnoreCase(movimientoRequest.getTipoMovimiento())
                    ? movimientoRequest.getValor() //monto positivo
                    : movimientoRequest.getValor().negate(); // RETIRO

            if ("RETIRO".equalsIgnoreCase(movimientoRequest.getTipoMovimiento())
                    && saldoAnterior.compareTo(movimientoRequest.getValor()) < 0) {
                throw new BusinessException("Saldo no disponible");
            }

            BigDecimal saldoResultante = saldoAnterior.add(valorMovimiento );

            MovimientoEntidad m = new MovimientoEntidad();
            m.setTipoMovimiento(movimientoRequest.getTipoMovimiento().toUpperCase());
            m.setValor(valorMovimiento);
            m.setSaldo(saldoResultante);
            m.setCuenta(resultado);
            m.setUsuarioCreacion(movimientoRequest.getUsuarioCreacion());
            m.setIpEquipo(movimientoRequest.getIpEquipo());
            movimientoRepositorio.persist(m);
            return mapearDtoMovimiento(m);

        } catch (jakarta.persistence.PersistenceException e) {
            throw new RuntimeException("Error al guardar movimiento: " + e.getMessage(), e);
        } catch (Exception e) {
            log.error("Error al registrar cliente: {}", e.getMessage(), e);
            throw new RuntimeException("Error inesperado al crear movimiento: ", e);
        }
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
    public List<MovimientoResponseDto> listarMovimientos(){
        try {
            return movimientoRepositorio.listarMovimientos()
                    .stream()
                    .map(this::mapearDtoMovimiento)
                    .toList();
        } catch (Exception e) {
            log.error("Error al listar movimientos: {}", e.getMessage(), e);
            throw new RuntimeException("Error inesperado al obtener movimientos", e);
        }
    }

    /**
     * <b> Método para poblar MovimientoResponseDto.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param movimiento movimiento
     * @return dto response movimiento
     */
    private MovimientoResponseDto mapearDtoMovimiento(MovimientoEntidad movimiento) {
        return new MovimientoResponseDto(movimiento.getId(),
                movimiento.getFecha(), movimiento.getTipoMovimiento(),
                movimiento.getValor(), movimiento.getSaldo(), movimiento.getCuenta().getNumeroCuenta());
    }

    /**
     * <b> Método para poblar listado MovimientoListadoResponseDto.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param movimiento movimiento
     * @return dto response movimiento
     */
    private MovimientoListadoResponseDto mapearDtoListadoMovimiento(MovimientoEntidad movimiento) {
        return new MovimientoListadoResponseDto(movimiento.getFecha(), movimiento.getCuenta().getCliente().getNombre(),
                movimiento.getCuenta().getNumeroCuenta(), movimiento.getCuenta().getTipoCuenta(), movimiento.getCuenta().getSaldoInicial(),
                movimiento.getCuenta().getEstado(), movimiento.getValor(), movimiento.getSaldo());
    }

    /**
     * <b> Método para la eliminación del último movimiento según número de cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param numeroCuenta
     * @return respuesta eliminación
     */
    @Transactional
    public boolean eliminarUltimoMovimiento(String numeroCuenta) {
        try {

            CuentaEntidad resultado = cuentaRepositorio.buscarPorCuenta(numeroCuenta)
                    .orElseThrow(() -> new RuntimeException("No se encuentra información de la cuenta: " + numeroCuenta));

            Optional<MovimientoEntidad> movimientoEliminar = movimientoRepositorio.ultimoPorCuenta(resultado.getId());

            movimientoRepositorio.deleteById(movimientoEliminar.get().getId());

            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar movimiento: " + e.getMessage(), e);
        }
    }

    /**
     * <b> Método para la actualización de la IP y fecha creación de la última cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 11/10/2025 $]
     * </p>
     *
     * @param requestMovimiento
     * @return respuesta actualización
     */
    @Transactional
    public MovimientoResponseDto actualizarMovimiento(MovimientoActualizaDTO requestMovimiento) {
        try {

            CuentaEntidad resultado = cuentaRepositorio.buscarPorCuenta(requestMovimiento.getNumeroCuenta())
                    .orElseThrow(() -> new RuntimeException("No se encuentra información de la cuenta: " + requestMovimiento.getNumeroCuenta()));

            MovimientoEntidad movimiento = movimientoRepositorio.ultimoPorCuenta(resultado.getId()).get();

            movimiento.setIpEquipo(requestMovimiento.getIpEquipo());

            return mapearDtoMovimiento(movimiento);

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar movimiento: " + e.getMessage(), e);
        }
    }

}
