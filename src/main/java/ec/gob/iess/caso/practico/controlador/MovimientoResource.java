/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.controlador;

import ec.gob.iess.caso.practico.dto.*;
import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import ec.gob.iess.caso.practico.servicio.MovimientoServicio;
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
 * MovimientoServicio. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 22:46:47 ]
 *          </p>
 */
@Path("/api/movimientos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MovimientoResource {

    @Inject
    MovimientoServicio movimientoServicio;

    @Operation(summary = "Listado movimientos cliente")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = MovimientoConsultaDto.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Listado movimientos",
                            value = """
      {
        "desde": "2025-10-01",
        "hasta": "2025-10-15",
        "identificacionCliente": "1723456789"
      }
      """
                    )
            )
    )
    /**
     * <b> Método para buscar listado de movimientos registrados de una identificación
     * de cliente.</b>
     *
     * <p>
     * [Author: ksanchez $, 09/10/2025 $]
     * </p>
     *
     * @return listado de movimientos cliente
     */
    @POST
    @Path("/buscar")
    public ApiResponse<List<MovimientoListadoResponseDto>> listarMovimientosFecha(@Valid MovimientoConsultaDto req) {
        var lista = movimientoServicio.listarMovimientosFecha(req);
        return ApiResponse.ok(lista, "Listado de movimientos");
    }

    @Operation(summary = "Creación movimiento")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = MovimientoCreacionDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Creación movimiento",
                            value = """
      {
        "numeroCuenta": "478758",
        "tipoMovimiento": "RETIRO",
        "valor": "150",
        "usuarioCreacion": "1723456789",
        "ipEquipo": "192.168.12.94"
      }
      """
                    )
            )
    )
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
    @POST
    public ApiResponse<MovimientoResponseDto> crearMovimiento(@Valid MovimientoCreacionDTO movimientoRequest){
        var movimientoResponseDTO = movimientoServicio.crearMovimiento(movimientoRequest);
        return ApiResponse.ok(movimientoResponseDTO,"Movimiento registrado");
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
    @GET
    @Operation(summary = "Listado movimientos")
    @APIResponse(responseCode = "200",
            content = @Content(schema = @Schema(implementation = ClienteResource.ApiResponseClientes.class)))
    public ApiResponse<List<MovimientoResponseDto>> listarMovimientos(){
        var listado = movimientoServicio.listarMovimientos();
        return ApiResponse.ok(listado,"Listado de movimientos");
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
    @DELETE
    @Path("/eliminacion/{numeroCuenta}")
    public ApiResponse<Boolean> eliminarUltimoMovimiento(@PathParam("numeroCuenta") String numeroCuenta) {
        boolean eliminado = movimientoServicio.eliminarUltimoMovimiento(numeroCuenta);
        if (eliminado) {
            return ApiResponse.ok(true, "Movimiento eliminado correctamente");
        } else {
            return ApiResponse.error("No se pudo eliminar el movimiento (no encontrado)");
        }
    }

    @Operation(summary = "Actualización movimiento")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = MovimientoActualizaDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Actualización movimiento",
                            value = """
      {
        "numeroCuenta": "478758",
        "ipEquipo": "192.168.10.10"
      }
      """
                    )
            )
    )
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
    @PUT
    public ApiResponse<MovimientoResponseDto> actualizarMovimiento(@Valid MovimientoActualizaDTO requestMovimiento) {

        var dto = movimientoServicio.actualizarMovimiento(requestMovimiento);
        return ApiResponse.ok(dto, "Movimiento actualizado correctamente");
    }

}
