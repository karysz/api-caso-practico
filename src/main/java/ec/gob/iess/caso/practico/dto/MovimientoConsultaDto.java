package ec.gob.iess.caso.practico.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import java.time.Instant;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovimientoConsultaDto {

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Schema(example = "2025-10-01", description = "Fecha inicial (yyyy-MM-dd)")
    private LocalDate desde;

    @NotNull
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Schema(example = "2025-10-10", description = "Fecha final (yyyy-MM-dd)")
    private LocalDate hasta;

    @NotBlank
    @Schema(example = "1723456789", description = "Identificación (cédula) del cliente")
    private String identificacionCliente;

}
