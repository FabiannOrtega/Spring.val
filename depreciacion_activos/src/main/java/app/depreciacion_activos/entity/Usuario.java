package app.depreciacion_activos.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    @Id
    private String idUsuario;

    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String email;
    private String password;

    @ManyToOne
    @JoinColumn(name = "id_departamento")
    private Departamento departamento;
}