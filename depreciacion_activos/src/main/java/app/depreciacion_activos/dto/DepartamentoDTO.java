package app.depreciacion_activos.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DepartamentoDTO {
    private String idDepartamento;
    private String nombre;
    private String descripcion;
}