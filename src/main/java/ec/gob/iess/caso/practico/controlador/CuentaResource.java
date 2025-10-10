package ec.gob.iess.caso.practico.controlador;

import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import ec.gob.iess.caso.practico.dto.CuentaCreateDTO;
import ec.gob.iess.caso.practico.dto.CuentaResponseDTO;
import ec.gob.iess.caso.practico.servicio.CuentaServicio;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CuentaResource {
    @Inject CuentaServicio servicio;

    private static CuentaResponseDTO toDTO(CuentaEntidad c){ /* mapper mostrado arriba */ return null; }

    @GET
    public ApiResponse<List<CuentaResponseDTO>> listar(){
        var lista = servicio.listar().stream().map(CuentaResource::toDTO).toList();
        return ApiResponse.ok(lista,"Listado de cuentas");
    }

    @GET @Path("/{id}")
    public ApiResponse<CuentaResponseDTO> obtener(@PathParam("id") Long id){
        CuentaEntidad c = servicio.obtener(id);
        if(c==null) throw new NotFoundException("Cuenta no encontrada");
        return ApiResponse.ok(toDTO(c),"Detalle de cuenta");
    }

    @POST
    public ApiResponse<CuentaResponseDTO> crear(@Valid CuentaCreateDTO req){
        CuentaEntidad c = new CuentaEntidad();
        c.setNumeroCuenta(req.getNumeroCuenta());
        c.setTipoCuenta(req.getTipoCuenta().toUpperCase());
        c.setSaldoInicial(req.getSaldoInicial());
        c.setEstado(req.getEstado());
        c.setUsuarioCreacion(req.getUsuarioCreacion());
        c.setIpEquipo(req.getIpEquipo());
        c = servicio.crear(c, req.getIdCliente());
        return ApiResponse.ok(toDTO(c),"Cuenta creada");
    }

    @PUT @Path("/{id}")
    public ApiResponse<CuentaResponseDTO> actualizar(@PathParam("id") Long id, @Valid CuentaCreateDTO req){
        CuentaEntidad nuevo = new CuentaEntidad();
        nuevo.setNumeroCuenta(req.getNumeroCuenta());
        nuevo.setTipoCuenta(req.getTipoCuenta());
        nuevo.setSaldoInicial(req.getSaldoInicial());
        nuevo.setEstado(req.getEstado());
        nuevo.setUsuarioCreacion(req.getUsuarioCreacion());
        nuevo.setIpEquipo(req.getIpEquipo());
        CuentaEntidad upd = servicio.actualizar(id, nuevo, req.getIdCliente());
        if(upd==null) throw new NotFoundException("Cuenta no encontrada");
        return ApiResponse.ok(toDTO(upd),"Cuenta actualizada");
    }

    @DELETE @Path("/{id}")
    public ApiResponse<Boolean> eliminar(@PathParam("id") Long id){
        return ApiResponse.ok(servicio.eliminar(id),"Cuenta eliminada");
    }
}
