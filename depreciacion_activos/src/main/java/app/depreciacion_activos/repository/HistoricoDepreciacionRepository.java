package app.depreciacion_activos.repository;

import app.depreciacion_activos.entity.HistoricoDepreciacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HistoricoDepreciacionRepository extends JpaRepository<HistoricoDepreciacion, String> {

    // historial por periodo
    List<HistoricoDepreciacion> findByPeriodoIdPeriodo(String idPeriodo);

    // historial por activo
    List<HistoricoDepreciacion> findByActivoIdActivo(String idActivo);

    List<HistoricoDepreciacion> findByActivo_TipoActivo_IdTipoActivo(String idTipoActivo);

}
