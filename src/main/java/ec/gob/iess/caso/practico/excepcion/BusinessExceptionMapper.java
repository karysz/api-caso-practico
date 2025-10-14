package ec.gob.iess.caso.practico.excepcion;

import ec.gob.iess.caso.practico.dto.base.ApiResponse;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class BusinessExceptionMapper implements ExceptionMapper<BusinessException> {
    @Override
    public Response toResponse(BusinessException ex) {
        return Response.status(ex.getStatus())
                .entity(ApiResponse.error(ex.getMessage()))
                .build();
    }
}
