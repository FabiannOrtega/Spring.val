package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipos_depreciacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoDepreciacion {

    @Id
    private String idTipoDepreciacion;

    private String nombre;

    private String descripcion;
}
