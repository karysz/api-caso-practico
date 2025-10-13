/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.controlador;

import ec.gob.iess.caso.practico.dto.*;
import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import ec.gob.iess.caso.practico.servicio.CuentaServicio;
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
 * CuentaServicio. </p>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 10 oct 2025 - 22:46:47 ]
 *          </p>
 */
@Path("/api/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResource {

    @Inject
    CuentaServicio cuentaServicio;

    /**
     * <b> Método para buscar listado de cuentas registradas.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @return listado de cuentas
     */
    @GET
    @Operation(summary = "Listado cuentas")
    @APIResponse(responseCode = "200",
            content = @Content(schema = @Schema(implementation = CuentaResource.ApiResponseCuentas.class)))
    public ApiResponse<List<CuentaResponseDTO>> listarCuentas(){
        var listado = cuentaServicio.listarCuentas();
        return ApiResponse.ok(listado,"Listado de cuentas");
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
    @GET @Path("/datos/{numeroCuenta}")
    public ApiResponse<CuentaResponseDTO> buscarPorCuenta(@PathParam("numeroCuenta") String numeroCuenta){
        return ApiResponse.ok(cuentaServicio.buscarPorCuenta(numeroCuenta), "Detalle de cuenta");
    }

    @Operation(summary = "Crear cuenta")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = CuentaCreacionDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Creación Cuenta",
                            value = """
      {
        "numeroCuenta": "1548526666",
        "tipoCuenta": "AHORRO",
        "saldoInicial": "5000",
        "estado": true,
        "identificacionCliente": "1723456789",
        "usuarioCreacion": "1723456789",
        "ipEquipo": "192.168.12.94"
      }
      """
                    )
            )
    )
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
    @POST
    public ApiResponse<CuentaResponseDTO> crearCuenta(@Valid CuentaCreacionDTO cuentaRequest){
        var cuentaResponseDTO = cuentaServicio.crearCuenta(cuentaRequest);
        return ApiResponse.ok(cuentaResponseDTO,"Cuenta creada");
    }

    @Operation(summary = "Actualizar cuenta")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = CuentaActualizaDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Actualización Cuenta",
                            value = """
      {
        "identificacionCliente": "1723456789",
        "numeroCuenta": "478758",
        "saldoInicial": "6200",
        "estado": "true",
        "usuarioCreacion": "1723456789",
        "ipEquipo": "192.168.12.94"
      }
      """
                    )
            )
    )
    /**
     * <b> Método para la actualización de una cuenta por identificación.</b>
     *
     * <p>
     * [Author: ksanchez $, 10/10/2025 $]
     * </p>
     *
     * @param requestCuenta
     * @return respuesta cuenta
     */
    @PUT
    public ApiResponse<CuentaResponseDTO> actualizarPorIdentificacion(@Valid CuentaActualizaDTO requestCuenta) {

        var dto = cuentaServicio.actualizarCuenta(requestCuenta);
        return ApiResponse.ok(dto, "Cuenta actualizada correctamente");
    }

    @Operation(summary = "Eliminar cuenta")
    @RequestBody(
            required = true,
            content = @Content(
                    schema = @Schema(implementation = CuentaEliminaDTO.class),
                    examples = @ExampleObject(
                            name = "Ejemplo Eliminación Cuenta",
                            value = """
      {
        "identificacionCliente": "1723456789",
        "numeroCuenta": "1548526666"
      }
      """
                    )
            )
    )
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
    @DELETE
    public ApiResponse<Boolean> eliminarCuentaIdentificacion(@Valid CuentaEliminaDTO requestCuenta) {
        boolean eliminado = cuentaServicio.eliminarCuentaIdentificacion(requestCuenta);
        if (eliminado) {
            return ApiResponse.ok(true, "Cuenta eliminado correctamente");
        } else {
            return ApiResponse.error("No se pudo eliminar la cuenta (no encontrado)");
        }
    }

    // Clases puente SOLO para documentar ApiResponse<T> (Swagger no infiere genéricos)
    @Schema(name = "ApiResponseCuenta")
    static class ApiResponseCuenta extends ApiResponse<CuentaResponseDTO> {}
    @Schema(name = "ApiResponseCuenta")
    static class ApiResponseCuentas extends ApiResponse<List<CuentaResponseDTO>> {}
}
