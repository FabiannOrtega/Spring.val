package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "activo_depreciacion")
@Getter
@Setter
public class ActivoDepreciacion {

    @Id
    @Column(name = "id_activo_depreciacion", length = 50)
    private String idActivoDepreciacion;

    @ManyToOne
    @JoinColumn(name = "id_activo", nullable = false)
    private Activo activo;

    @ManyToOne
    @JoinColumn(name = "id_tipo_depreciacion", nullable = false)
    private TipoDepreciacion tipoDepreciacion;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "estado", length = 20, nullable = false)
    private String estado; // activo, pausado, finalizado
}
