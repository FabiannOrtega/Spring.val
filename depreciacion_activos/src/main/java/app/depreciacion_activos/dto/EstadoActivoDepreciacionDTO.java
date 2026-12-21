package app.depreciacion_activos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class EstadoActivoDepreciacionDTO {
    private String idActivo;
    private String nombre;
    private String departamento;
    private String tipo;
    private boolean depreciacionActiva;
    private LocalDate fechaAdquisicion;
    private BigDecimal valorAdquisicion;
}
