package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "historico_depreciacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HistoricoDepreciacion {

    @Id
    private String idHistorico;

    @ManyToOne
    @JoinColumn(name = "id_activo")
    private Activo activo;

    @ManyToOne
    @JoinColumn(name = "id_periodo")
    private Periodo periodo;

    private BigDecimal valorDepreciado;
    private BigDecimal valorLibro;
}