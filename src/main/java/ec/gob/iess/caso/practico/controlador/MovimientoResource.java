/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.controlador;

import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import ec.gob.iess.caso.practico.dto.MovimientoCreateDTO;
import ec.gob.iess.caso.practico.dto.MovimientoResponseDto;
import ec.gob.iess.caso.practico.servicio.MovimientoServicio;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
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
    @Inject MovimientoServicio servicio;

    private static MovimientoResponseDto toDTO(MovimientoEntidad m){ /* mapper mostrado arriba */ return null; }

    @GET
    public ApiResponse<List<MovimientoResponseDto>> listar(){
        var lista = servicio.listar().stream().map(MovimientoResource::toDTO).toList();
        return ApiResponse.ok(lista,"Listado de movimientos");
    }

    @GET @Path("/{id}")
    public ApiResponse<MovimientoResponseDto> obtener(@PathParam("id") Long id){
        MovimientoEntidad m = servicio.obtener(id);
        if(m==null) throw new NotFoundException("Movimiento no encontrado");
        return ApiResponse.ok(toDTO(m),"Detalle de movimiento");
    }

    @POST
    public ApiResponse<MovimientoResponseDto> crear(@Valid MovimientoCreateDTO req){
        MovimientoEntidad m = servicio.registrar(
                req.getIdCuenta(), req.getTipoMovimiento().toUpperCase(), req.getValor(),
                req.getUsuarioCreacion(), req.getIpEquipo());
        return ApiResponse.ok(toDTO(m),"Movimiento registrado");
    }
}
