package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.TipoDepreciacionDTO;
import app.depreciacion_activos.entity.TipoDepreciacion;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.TipoActivoRepository;
import app.depreciacion_activos.repository.TipoDepreciacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TipoDepreciacionService {

    private final TipoDepreciacionRepository tipoDepreRepo;
    private final TipoActivoRepository tipoActivoRepo;

    // ==========================================================
    // LISTAR
    // ==========================================================

    public List<TipoDepreciacionDTO> listarTipoDepreciacion() {

        return tipoDepreRepo.findAll().stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================

    public TipoDepreciacion getTipoDepreciacionById(String id) {

        return tipoDepreRepo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Tipo de depreciación no encontrado"
                        )
                );
    }

    // ==========================================================
    // CREAR
    // ==========================================================

    public TipoDepreciacionDTO guardarTipoDepreciacion(
            TipoDepreciacion tipoDepreciacion) {

        validarTipoDepreciacion(tipoDepreciacion);

        // No permitir IDs duplicados
        if (tipoDepreRepo.existsById(
                tipoDepreciacion.getIdTipoDepreciacion())) {

            throw new ValidacionException(
                    "Ya existe un tipo de depreciación registrado con el ID: "
                            + tipoDepreciacion.getIdTipoDepreciacion()
            );
        }

        TipoDepreciacion saved =
                tipoDepreRepo.save(tipoDepreciacion);

        return entityToDTO(saved);
    }

    // ==========================================================
    // EDITAR
    // ==========================================================

    public TipoDepreciacionDTO actualizarTipoDepreciacion(
            TipoDepreciacion tipoDepreciacion) {

        validarTipoDepreciacion(tipoDepreciacion);

        TipoDepreciacion existente =
                tipoDepreRepo.findById(
                        tipoDepreciacion.getIdTipoDepreciacion()
                ).orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Tipo de depreciación no encontrado con ID: "
                                        + tipoDepreciacion
                                        .getIdTipoDepreciacion()
                        )
                );

        existente.setNombre(
                tipoDepreciacion.getNombre()
        );

        existente.setDescripcion(
                tipoDepreciacion.getDescripcion()
        );

        TipoDepreciacion actualizado =
                tipoDepreRepo.save(existente);

        return entityToDTO(actualizado);
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    public void eliminarTipoDepreciacion(String id) {

        if (!tipoDepreRepo.existsById(id)) {

            throw new RecursoNoEncontradoException(
                    "Tipo de depreciación no encontrado"
            );
        }

        // No permitir eliminar si está siendo utilizado
        // por algún tipo de activo.
        if (tipoActivoRepo
                .existsByTipoDepreciacion_IdTipoDepreciacion(id)) {

            throw new ValidacionException(
                    "No se puede eliminar: existen tipos de activos asociados a este tipo de depreciación."
            );
        }

        tipoDepreRepo.deleteById(id);
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarTipoDepreciacion(
            TipoDepreciacion tipoDepreciacion) {

        if (tipoDepreciacion == null) {

            throw new ValidacionException(
                    "El tipo de depreciación es obligatorio"
            );
        }

        if (tipoDepreciacion.getIdTipoDepreciacion() == null ||
                tipoDepreciacion.getIdTipoDepreciacion()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "ID obligatorio"
            );
        }

        if (tipoDepreciacion.getNombre() == null ||
                tipoDepreciacion.getNombre()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "Nombre obligatorio"
            );
        }
    }

    // ==========================================================
    // ENTITY -> DTO
    // ==========================================================

    public TipoDepreciacionDTO entityToDTO(
            TipoDepreciacion tipoDepreciacion) {

        return new TipoDepreciacionDTO(
                tipoDepreciacion.getIdTipoDepreciacion(),
                tipoDepreciacion.getNombre(),
                tipoDepreciacion.getDescripcion()
        );
    }
}
