package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipos_activos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoActivo {

    @Id
    private String idTipoActivo;

    private String nombre;

    private int vidaUtil; // años

    @ManyToOne
    @JoinColumn(name = "id_tipo_depreciacion")
    private TipoDepreciacion tipoDepreciacion;
}
