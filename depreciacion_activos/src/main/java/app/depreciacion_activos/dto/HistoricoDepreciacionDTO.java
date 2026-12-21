package app.depreciacion_activos.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoricoDepreciacionDTO {
    private String idHistorico;
    private String idActivo;
    private String idPeriodo;
    private BigDecimal valorDepreciado;
    private BigDecimal valorLibro;
}