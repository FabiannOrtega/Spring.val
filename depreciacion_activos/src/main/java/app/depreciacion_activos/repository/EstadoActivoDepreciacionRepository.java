package app.depreciacion_activos.repository;

import app.depreciacion_activos.entity.Activo;
import app.depreciacion_activos.entity.ActivoDepreciacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstadoActivoDepreciacionRepository extends JpaRepository<ActivoDepreciacion, String> {

    boolean existsByActivoAndEstado(Activo activo, String estado);

    // Obtener registro de depreciación de un activo
    Optional<ActivoDepreciacion> findByActivo(Activo activo);
    List<ActivoDepreciacion> findByEstado(String estado);
}
