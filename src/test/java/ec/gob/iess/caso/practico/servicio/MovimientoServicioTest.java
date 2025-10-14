/**
 * Copyright 2025 INSTITUTO ECUATORIANO DE SEGURIDAD SOCIAL - ECUADOR.
 * Todos los derechos reservados.
 */

package ec.gob.iess.caso.practico.servicio;

import ec.gob.iess.caso.practico.dto.MovimientoConsultaDto;
import ec.gob.iess.caso.practico.dto.MovimientoListadoResponseDto;
import ec.gob.iess.caso.practico.entidad.ClienteEntidad;
import ec.gob.iess.caso.practico.entidad.CuentaEntidad;
import ec.gob.iess.caso.practico.entidad.MovimientoEntidad;
import ec.gob.iess.caso.practico.repositorio.MovimientoRepositorio;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * <b> Clase pruebas unitarias movimiento a nivel de métodos.</b>
 *
 * @author ksanchez
 *
 * @version Revision: 1.0
 *          <p>
 *          [Author: ksanchez , Date: 14 oct 2025 - 09:40:47 ]
 *          </p>
 */
@ExtendWith(MockitoExtension.class)
class MovimientoServicioTest {

    @Mock MovimientoRepositorio repo;

    @InjectMocks MovimientoServicio servicio;

    @Test
    void listarPorFechasYCliente_mapeaCorrectamenteDTO() {
        // Arrange: construir entidades mínimas
        var cli = new ClienteEntidad();
        cli.setIdentificacion("1723456789");
        cli.setNombre("Jose Lema");

        var cta = new CuentaEntidad();
        cta.setNumeroCuenta("478758");
        cta.setTipoCuenta("AHORRO");
        cta.setSaldoInicial(new BigDecimal("2000.00"));
        cta.setEstado(true);
        cta.setCliente(cli);

        var mov = new MovimientoEntidad();
        mov.setId(100L);
        mov.setFecha(Instant.parse("2025-10-05T10:00:00Z"));
        mov.setTipoMovimiento("DEPOSITO");
        mov.setValor(new BigDecimal("100.00"));
        mov.setSaldo(new BigDecimal("2100.00"));
        mov.setCuenta(cta);

        when(repo.buscarPorFechasYcliente(any(), any(), eq("1723456789")))
                .thenReturn(List.of(mov));

        var req = MovimientoConsultaDto.builder()
                .desde(LocalDate.parse("2025-10-01"))
                .hasta(LocalDate.parse("2025-10-10"))
                .identificacionCliente("1723456789")
                .build();

        // Act
        List<MovimientoListadoResponseDto> out = servicio.listarMovimientosFecha(req);

        // Assert
        assertEquals(1, out.size());
        var dto = out.get(0);
        assertEquals("Jose Lema", dto.getNombreCliente());
        assertEquals("478758", dto.getNumeroCuenta());
        assertEquals("AHORRO", dto.getTipoCuenta());
        assertEquals(new BigDecimal("2000.00"), dto.getSaldoInicial());
        assertEquals(Boolean.TRUE, dto.getEstadoCuenta());
        assertEquals(new BigDecimal("100.00"), dto.getMovimiento());
        assertEquals(new BigDecimal("2100.00"), dto.getSaldoDisponible());

        // Verifica que el repo fue invocado con la cédula correcta
        verify(repo).buscarPorFechasYcliente(any(), any(), eq("1723456789"));
        verifyNoMoreInteractions(repo);
    }
}
