/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.dto.ClienteActualizaDTO;
import ec.gob.iess.caso.practico.dto.ClienteCreateDTO;
import ec.gob.iess.caso.practico.dto.ClienteResponseDTO;
import ec.gob.iess.caso.practico.entidad.ClienteEntidad;
import ec.gob.iess.caso.practico.repositorio.ClienteRepositorio;
import ec.gob.iess.caso.practico.repositorio.CuentaRepositorio;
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
 * devolviendo DTOs cumple con el contrato definido en la interfaz ClienteServicio </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 17:40:12 ]
 *          </p>
 */
@ApplicationScoped
public class ClienteServicio {

    private static final Logger log = LoggerFactory.getLogger(ClienteServicio.class);

    @Inject
    ClienteRepositorio clienteRepositorio;
    @Inject
    CuentaRepositorio cuentaRepositorio;
    @Inject
    MovimientoRepositorio movimientoRepositorio;

    /**
     * <b> Método para buscar listado de clientes registrados.</b>
     *
     * <p>
     * [Author: ksanchez $, 09/10/2025 $]
     * </p>
     *
     * @return listado de clientes
     */
    public List<ClienteResponseDTO> listarClientes(){
        try {
            return clienteRepositorio.listarClientes()
                    .stream()
                    .map(this::mapearDtoCliente)
                    .toList();
        } catch (Exception e) {
            log.error("Error al listar clientes: {}", e.getMessage(), e);
            throw new RuntimeException("Error inesperado al obtener clientes", e);
        }
    }

    /**
     * <b> Método para el registro de un nuevo cliente.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param clienteRequest
     * @return respuesta registro
     */
    @Transactional
    public ClienteResponseDTO crearCliente(ClienteCreateDTO clienteRequest) {
        try {

            if (clienteRepositorio.existeIdentificacion(clienteRequest.getIdentificacion())) {
                throw new RuntimeException("La identificación ya está registrada");
            }

            ClienteEntidad datos = new ClienteEntidad();
            datos.setNombre(clienteRequest.getNombre());
            datos.setGenero(clienteRequest.getGenero());
            datos.setEdad(clienteRequest.getEdad());
            datos.setIdentificacion(clienteRequest.getIdentificacion());
            datos.setDireccion(clienteRequest.getDireccion());
            datos.setTelefono(clienteRequest.getTelefono());
            datos.setContrasena(clienteRequest.getContrasena());
            datos.setEstado(clienteRequest.getEstado());
            datos.setUsuarioCreacion(clienteRequest.getUsuarioCreacion());
            datos.setIpEquipo(clienteRequest.getIpEquipo());

            clienteRepositorio.persist(datos);

            return mapearDtoCliente(datos);

        } catch (jakarta.persistence.PersistenceException e) {
            throw new RuntimeException("Error al guardar cliente: " + e.getMessage(), e);
        } catch (Exception e) {
            log.error("Error al registrar cliente: {}", e.getMessage(), e);
            throw new RuntimeException("Error inesperado al crear cliente: ", e);
        }
    }

    /**
     * <b> Método para la actualización de un cliente por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param identificacion
     * @param requestCliente
     * @return respuesta cliente
     */
    @Transactional
    public ClienteResponseDTO actualizarPorIdentificacion(String identificacion, ClienteActualizaDTO requestCliente) {
        try {

            ClienteEntidad cliente = clienteRepositorio.buscarPorIndentificacion(identificacion)
                    .orElseThrow(() -> new NotFoundException("Cliente no encontrado con la identificación: " + identificacion));

            cliente.setDireccion(requestCliente.getDireccion());
            cliente.setTelefono(requestCliente.getTelefono());
            cliente.setContrasena(requestCliente.getContrasena());
            cliente.setEstado(requestCliente.getEstado());
            cliente.setUsuarioCreacion(requestCliente.getUsuarioCreacion());
            cliente.setIpEquipo(requestCliente.getIpEquipo());

            return mapearDtoCliente(cliente);

        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar cliente: " + e.getMessage(), e);
        }
    }

    /**
     * <b> Método para la eliminación de un cliente por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param identificacion
     * @return respuesta cliente
     */
    @Transactional
    public boolean eliminarPorIdentificacion(String identificacion) {
        try {
            ClienteEntidad cliente = clienteRepositorio.buscarPorIndentificacion(identificacion)
                    .orElseThrow(() -> new NotFoundException("Cliente no encontrado con la identificación: " + identificacion));
            Long idCliente = cliente.getId();

            if (movimientoRepositorio.existePorCliente(idCliente)) {
                throw new RuntimeException("No se puede eliminar: el cliente tiene movimientos registrados");
            }

            long totalCuentas = cuentaRepositorio.contarPorClienteId(idCliente);
            if (totalCuentas > 0) {
                throw new RuntimeException("No se puede eliminar: el cliente tiene cuentas registradas");
            }

            clienteRepositorio.delete(cliente);
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar cliente: " + e.getMessage(), e);
        }
    }

    /**
     * <b> Método para consultar un cliente por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param identificacion cliente
     * @return dto response cliente
     */
    public ClienteResponseDTO obtenerClienteIdentificacion(String identificacion) {
        var resultado = clienteRepositorio.buscarPorIndentificacion(identificacion).orElseThrow(() -> new NotFoundException("Cliente no encontrado"));
        return mapearDtoCliente(resultado);
    }

    /**
     * <b> Método para consultar un cliente por id cliente.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param idCliente cliente
     * @return dto response cliente
     */
    public ClienteResponseDTO obtenerClienteId(Long idCliente) {
        var resultado = clienteRepositorio.buscarPorId(idCliente)
                .orElseThrow(() -> new NotFoundException("Cliente no encontrado"));
        return mapearDtoCliente(resultado);
    }

    /**
     * <b> Método para poblar ClienteResponseDTO.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param cliente datos
     * @return dto response cliente
     */
    private ClienteResponseDTO mapearDtoCliente(ClienteEntidad cliente) {
        return new ClienteResponseDTO(cliente.getId(),
                cliente.getNombre(), cliente.getGenero(),
                cliente.getEdad(), cliente.getIdentificacion(), cliente.getDireccion(), cliente.getTelefono(), cliente.getEstado());
    }

}
