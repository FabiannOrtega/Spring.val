package app.depreciacion_activos.repository;

import app.depreciacion_activos.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    Usuario findByIdUsuario(String idUsuario);

    java.util.Optional<Usuario> findByEmail(String email);

    boolean existsByDepartamento_IdDepartamento(String idDepartamento);
}
