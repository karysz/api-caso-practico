package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.dto.CuentaEliminaDTO;
import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.repositorio.CuentaRepositorio;
import ec.gob.iess.caso.practico.repositorio.MovimientoRepositorio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CuentaServicioTest {

    @Mock
    CuentaRepositorio cuentaRepo;
    @Mock
    MovimientoRepositorio movRepo;

    @InjectMocks CuentaServicio servicio;

    @Test
    void eliminarPorIdentificacionYNumero_invocaRepositorio() {

        CuentaEliminaDTO requestCuenta = new CuentaEliminaDTO();
        requestCuenta.setNumeroCuenta("478758");
        requestCuenta.setIdentificacionCliente("1723456789");

        var cuenta = new CuentaEntidad(); cuenta.setId(10L);

        when(cuentaRepo.encontrarCuentaIdentificacion(requestCuenta.getNumeroCuenta(), requestCuenta.getIdentificacionCliente()))
                .thenReturn(Optional.of(cuenta));
        when(movRepo.existePorCuenta(10L)).thenReturn(false);

        boolean ok = servicio.eliminarCuentaIdentificacion(requestCuenta);

        assertTrue(ok);
        verify(cuentaRepo).delete(cuenta);
    }
}
