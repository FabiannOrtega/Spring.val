package app.depreciacion_activos.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActivoDTO {
    private String idActivo;
    private String nombre;
    private String descripcion;
    private LocalDate fechaAdquisicion;
    private BigDecimal valorAdquisicion;
    private BigDecimal valorResidual;

    private String nombreDepartamento;
    private String nombreTipoActivo;
}