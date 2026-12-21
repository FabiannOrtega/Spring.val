package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "periodos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Periodo {

    @Id
    @Column(name = "id_periodo")
    private String idPeriodo;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "descripcion")
    private String descripcion;
}
