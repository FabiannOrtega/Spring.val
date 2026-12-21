package app.depreciacion_activos.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoActivoDTO {
    private String idTipoActivo;
    private String nombre;
    private int vidaUtil;
    private String idTipoDepreciacion; // referencia al tipo de depreciación
}