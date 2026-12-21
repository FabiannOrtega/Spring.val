package app.depreciacion_activos.repository;

import app.depreciacion_activos.entity.TipoActivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoActivoRepository extends JpaRepository<TipoActivo, String> {

    boolean existsByTipoDepreciacion_IdTipoDepreciacion(String idTipoDepreciacion);

}
