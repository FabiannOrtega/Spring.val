package app.depreciacion_activos.dto;

import lombok.*;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeriodoDTO {
    private String idPeriodo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String descripcion;
}