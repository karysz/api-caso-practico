/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.controlador;

import ec.gob.iess.caso.practico.dto.ClienteActualizaDTO;
import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import ec.gob.iess.caso.practico.dto.ClienteCreacionDTO;
import ec.gob.iess.caso.practico.dto.ClienteResponseDTO;
import ec.gob.iess.caso.practico.servicio.ClienteServicio;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.ExampleObject;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import java.util.List;

/**
 * <b> Clase controlador para gestionar las operaciones
 * relacionadas con los servicios. Expone endpoints REST de interacción -
 * ClienteServicio. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 22:46:47 ]
 *          </p>
 */
@Path("/api/clientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject ClienteServicio clienteServicio;

    /**
     * <b> Método para buscar listado de clientes registrados.</b>
     *
     * <p>
     * [Author: ksanchez $, 09/10/2025 $]
     * </p>
     *
     * @return listado de clientes
     */
    @GET
    @Operation(summary = "Listado clientes")
    @APIResponse(responseCode = "200",
            content = @Content(schema = @Schema(implementation = ApiResponseClientes.class)))
    public ApiResponse<List<ClienteResponseDTO>> listarClientes(){
        var listado = clienteServicio.listarClientes();
        return ApiResponse.ok(listado,"Listado de clientes");
    }

    @Operation(summary = "Crear cliente")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = ClienteCreacionDTO.class),
                    examples = {
                            @ExampleObject(
                                    name = "Ejemplo creación",
                                    value = """
        {
          "nombre": "Karina",
          "genero": "F",
          "edad": 31,
          "identificacion": "1726816497",
          "direccion": "Chillogallo",
          "telefono": "0952415285",
          "contrasena": "pruebas123",
          "estado": true,
          "usuarioCreacion": "1726816497",
          "ipEquipo": "192.168.12.94"
        }
        """
                            )
                    }
            )
    )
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
    @POST
    public ApiResponse<ClienteResponseDTO> crearCliente(@Valid ClienteCreacionDTO clienteRequest){
        var clienteResponseDTO = clienteServicio.crearCliente(clienteRequest);
        return ApiResponse.ok(clienteResponseDTO,"Cliente creado");
    }

    @Operation(summary = "Actualizar por identificación")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = ClienteActualizaDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Actualización",
                            value = """
      {
        "identificacion": "1711122233",
        "direccion": "Chillogallo Sur",
        "telefono": "0999999999",
        "contrasena": "nuevaClave123",
        "estado": true,
        "usuarioCreacion": "1711122233",
        "ipEquipo": "192.168.12.95"
      }
      """
                    )
            )
    )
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
    @PUT
    @Path("/actualiza")
    public ApiResponse<ClienteResponseDTO> actualizarPorIdentificacion(
            @Valid ClienteActualizaDTO requestCliente) {

        var dto = clienteServicio.actualizarPorIdentificacion(requestCliente);
        return ApiResponse.ok(dto, "Cliente actualizado correctamente");
    }

    @Operation(summary = "Eliminar por identificación")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = ClienteActualizaDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Eliminación",
                            value = """
      {
        "identificacion": "1719988776"
      }
      """
                    )
            )
    )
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
    @DELETE
    @Path("/elimina/{identificacion}")
    public ApiResponse<Boolean> eliminarPorIdentificacion(@PathParam("identificacion") String identificacion) {
        boolean eliminado = clienteServicio.eliminarPorIdentificacion(identificacion);
        if (eliminado) {
            return ApiResponse.ok(true, "Cliente eliminado correctamente");
        } else {
            return ApiResponse.error("No se pudo eliminar el cliente (no encontrado)");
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
    @GET @Path("/datos/{identificacion}")
    public ApiResponse<ClienteResponseDTO> obtenerPorIdentificacion(@PathParam("identificacion") String identificacion){
        return ApiResponse.ok(clienteServicio.obtenerClienteIdentificacion(identificacion), "Detalle de cliente");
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
    @GET @Path("/{id}")
    public ApiResponse<ClienteResponseDTO> obtenerClienteId(@PathParam("id") Long idCliente){
        return ApiResponse.ok(clienteServicio.obtenerClienteId(idCliente), "Información cliente éxito");
    }

    // Clases puente SOLO para documentar ApiResponse<T> (Swagger no infiere genéricos)
    @Schema(name = "ApiResponseCliente")
    static class ApiResponseCliente extends ApiResponse<ClienteResponseDTO> {}
    @Schema(name = "ApiResponseClientes")
    static class ApiResponseClientes extends ApiResponse<List<ClienteResponseDTO>> {}
}
