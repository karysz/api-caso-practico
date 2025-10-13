/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.dto.*;
import ec.gob.iess.caso.practico.entidad.ClienteEntidad;
import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.repositorio.CuentaRepositorio;
import ec.gob.iess.caso.practico.repositorio.ClienteRepositorio;
import ec.gob.iess.caso.practico.repositorio.MovimientoRepositorio;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

/**
 *
 * <b> Clase que representa la lógica del negocio real utilizando repositorio y
 * devolviendo DTOs cumple con el contrato definido en la interfaz CuentaServicio </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 17:40:12 ]
 *          </p>
 */
@ApplicationScoped
public class CuentaServicio {

    private static final Logger log = LoggerFactory.getLogger(CuentaServicio.class);

    @Inject
    CuentaRepositorio cuentaRepositorio;

    @Inject
    ClienteRepositorio clienteRepositorio;

    @Inject
    MovimientoRepositorio movimientoRepositorio;

    /**
     * <b> Método para buscar listado de cuentas registradas.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @return listado de cuentas
     */
    public List<CuentaResponseDTO> listarCuentas(){
        try {
            return cuentaRepositorio.listarCuentas()
                    .stream()
                    .map(this::mapearDtoCuenta)
                    .toList();
        } catch (Exception e) {
            log.error("Error al listar cuentas: {}", e.getMessage(), e);
            throw new RuntimeException("Error inesperado al obtener cuentas", e);
        }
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
    public CuentaResponseDTO buscarPorCuenta(String numeroCuenta) {
        var resultado = cuentaRepositorio.buscarPorCuenta(numeroCuenta).orElseThrow(() -> new NotFoundException("Cuenta no encontrada"));
        return mapearDtoCuenta(resultado);
    }

    /**
     * <b> Método para el registro de una nueva cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param cuentaRequest
     * @return respuesta registro
     */
    @Transactional
    public CuentaResponseDTO crearCuenta(CuentaCreacionDTO cuentaRequest) {
        try {

            if (cuentaRepositorio.existeNumeroCuenta(cuentaRequest.getNumeroCuenta())) {
                throw new RuntimeException("El número de cuenta ya está registrada");
            }

            CuentaEntidad datos = new CuentaEntidad();
            datos.setNumeroCuenta(cuentaRequest.getNumeroCuenta());
            datos.setTipoCuenta(cuentaRequest.getTipoCuenta());
            datos.setSaldoInicial(cuentaRequest.getSaldoInicial());
            datos.setEstado(cuentaRequest.getEstado());
            ClienteEntidad resultado = clienteRepositorio.buscarPorIndentificacion(cuentaRequest.getIdentificacionCliente())
                    .orElseThrow(() -> new RuntimeException("No se encuentra información del cliente."));
            datos.setCliente(resultado);
            datos.setUsuarioCreacion(cuentaRequest.getUsuarioCreacion());
            datos.setIpEquipo(cuentaRequest.getIpEquipo());

            cuentaRepositorio.persist(datos);

            return mapearDtoCuenta(datos);

        } catch (jakarta.persistence.PersistenceException e) {
            throw new RuntimeException("Error al guardar cuenta: " + e.getMessage(), e);
        } catch (Exception e) {
            log.error("Error al registrar cuenta: {}", e.getMessage(), e);
            throw new RuntimeException("Error inesperado al crear cuenta: ", e);
        }
    }

    /**
     * <b> Método para la actualización de una cuenta por identificación cliente
     * y número de cuenta.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param requestCuenta
     * @return respuesta cuenta
     */
    @Transactional
    public CuentaResponseDTO actualizarCuenta(CuentaActualizaDTO requestCuenta) {
        try {

            CuentaEntidad cuenta = cuentaRepositorio.encontrarCuentaIdentificacion(requestCuenta.getNumeroCuenta(), requestCuenta.getIdentificacionCliente())
                    .orElseThrow(() -> new NotFoundException("Cuenta de cliente no encontrado con la identificación: " + requestCuenta.getIdentificacionCliente()));

            Long idCuenta = cuenta.getId();

            if (movimientoRepositorio.existePorCuenta(idCuenta)) {
                throw new RuntimeException("No se puede actualizar: la cuenta tiene movimientos registrados");
            }

            cuenta.setSaldoInicial(requestCuenta.getSaldoInicial());
            cuenta.setEstado(requestCuenta.getEstado());
            cuenta.setUsuarioCreacion(requestCuenta.getUsuarioCreacion());
            cuenta.setIpEquipo(requestCuenta.getIpEquipo());

            return mapearDtoCuenta(cuenta);

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar cuenta: " + e.getMessage(), e);
        }
    }

    /**
     * <b> Método para la eliminación de una cuenta por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param requestCuenta
     * @return respuesta cuenta
     */
    @Transactional
    public boolean eliminarCuentaIdentificacion(CuentaEliminaDTO requestCuenta) {
        try {
            CuentaEntidad cuenta = cuentaRepositorio.encontrarCuentaIdentificacion(requestCuenta.getNumeroCuenta(), requestCuenta.getIdentificacionCliente())
                    .orElseThrow(() -> new NotFoundException("Cuenta de cliente no encontrado con la identificación: " + requestCuenta.getIdentificacionCliente()));

            Long idCuenta = cuenta.getId();

            if (movimientoRepositorio.existePorCuenta(idCuenta)) {
                throw new RuntimeException("No se puede eliminar: la cuenta tiene movimientos registrados");
            }

            cuentaRepositorio.delete(cuenta);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar cuenta: " + e.getMessage(), e);
        }
    }

    /**
     * <b> Método para poblar CuentaResponseDTO.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param cuenta datos
     * @return dto response cuenta
     */
    private CuentaResponseDTO mapearDtoCuenta(CuentaEntidad cuenta) {
        return new CuentaResponseDTO(cuenta.getId(),
                cuenta.getNumeroCuenta(), cuenta.getTipoCuenta(),
                cuenta.getEstado(), cuenta.getCliente().getIdentificacion(), cuenta.getSaldoInicial());
    }

}
