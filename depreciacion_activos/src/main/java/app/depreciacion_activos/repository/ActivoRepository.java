package app.depreciacion_activos.repository;

import app.depreciacion_activos.dto.EstadoActivoDepreciacionDTO;
import app.depreciacion_activos.entity.Activo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivoRepository extends JpaRepository<Activo, String> {

    List<Activo> findByDepartamentoIdDepartamento(String idDepartamento);
    List<Activo> findByTipoActivo_IdTipoActivo(String idTipoActivo);

    @Query("""
    SELECT new app.depreciacion_activos.dto.EstadoActivoDepreciacionDTO(
        a.idActivo,
        a.nombre,
        d.nombre,
        t.nombre,
        CASE WHEN ad.estado = 'activo' THEN true ELSE false END,
        a.fechaAdquisicion,
        a.valorAdquisicion
    )
    FROM Activo a
    LEFT JOIN a.departamento d
    LEFT JOIN a.tipoActivo t
    LEFT JOIN ActivoDepreciacion ad 
           ON ad.activo = a AND ad.estado = 'activo'
    ORDER BY a.idActivo
    """)
    List<EstadoActivoDepreciacionDTO> listarActivosParaPantalla();
}


