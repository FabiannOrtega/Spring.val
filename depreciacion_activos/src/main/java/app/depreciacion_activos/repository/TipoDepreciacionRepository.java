package app.depreciacion_activos.repository;

import app.depreciacion_activos.entity.TipoDepreciacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoDepreciacionRepository extends JpaRepository<TipoDepreciacion, String> {
}