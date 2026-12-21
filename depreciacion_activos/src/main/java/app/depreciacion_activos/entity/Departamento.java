package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "departamentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Departamento {

    @Id
    private String idDepartamento;

    private String nombre;

    private String descripcion;
}