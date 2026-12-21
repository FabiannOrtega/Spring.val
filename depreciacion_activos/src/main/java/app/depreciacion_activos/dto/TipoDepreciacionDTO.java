package app.depreciacion_activos.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoDepreciacionDTO {
    private String idTipoDepreciacion;
    private String nombre;
    private String descripcion;
}