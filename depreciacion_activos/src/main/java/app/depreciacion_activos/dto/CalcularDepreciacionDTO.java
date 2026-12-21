package app.depreciacion_activos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@AllArgsConstructor
public class CalcularDepreciacionDTO {

    private String idActivo;
    private String nombre;
    private String departamento;
    private String tipoDepreciacion;
    private LocalDate fechaAdquisicion;
    private BigDecimal valorAdquisicion;
    private BigDecimal valorResidual;
    private Integer vidaUtil;
    private BigDecimal depreciacionPeriodo;
    private BigDecimal valorEnLibros;
}