package app.depreciacion_activos.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioDTO {
    private String idUsuario;
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String email;
    private String idDepartamento; // solo el id del departamento
}