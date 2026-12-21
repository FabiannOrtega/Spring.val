package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.TipoActivoDTO;
import app.depreciacion_activos.entity.TipoActivo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.ActivoRepository;
import app.depreciacion_activos.repository.TipoActivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TipoActivoService {

    private final TipoActivoRepository tipoRepo;
    private final ActivoRepository activoRepo;

    // ==========================================================
    // LISTAR
    // ==========================================================

    public List<TipoActivoDTO> listarTipos() {

        return tipoRepo.findAll().stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================

    public TipoActivo getTipoById(String id) {

        return tipoRepo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Tipo de activo no encontrado con ID: " + id
                        )
                );
    }

    // ==========================================================
    // CREAR
    // ==========================================================

    public TipoActivoDTO guardarTipo(TipoActivo tipo) {

        validarTipo(tipo);

        // Evitar IDs duplicados
        if (tipoRepo.existsById(tipo.getIdTipoActivo())) {

            throw new ValidacionException(
                    "Ya existe un tipo de activo registrado con el ID: "
                            + tipo.getIdTipoActivo()
            );
        }

        TipoActivo saved =
                tipoRepo.save(tipo);

        return entityToDTO(saved);
    }

    // ==========================================================
    // EDITAR
    // ==========================================================

    public TipoActivoDTO actualizarTipo(TipoActivo tipo) {

        validarTipo(tipo);

        TipoActivo existente =
                tipoRepo.findById(tipo.getIdTipoActivo())
                        .orElseThrow(() ->
                                new RecursoNoEncontradoException(
                                        "Tipo de activo no encontrado con ID: "
                                                + tipo.getIdTipoActivo()
                                )
                        );

        existente.setNombre(tipo.getNombre());
        existente.setVidaUtil(tipo.getVidaUtil());
        existente.setTipoDepreciacion(
                tipo.getTipoDepreciacion()
        );

        TipoActivo actualizado =
                tipoRepo.save(existente);

        return entityToDTO(actualizado);
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    public void eliminarTipo(String id) {

        if (!tipoRepo.existsById(id)) {

            throw new RecursoNoEncontradoException(
                    "Tipo de activo no encontrado"
            );
        }

        // No permitir eliminar si existen activos asociados
        if (!activoRepo
                .findByTipoActivo_IdTipoActivo(id)
                .isEmpty()) {

            throw new ValidacionException(
                    "No se puede eliminar: existen activos asociados a este tipo."
            );
        }

        tipoRepo.deleteById(id);
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarTipo(TipoActivo tipo) {

        if (tipo == null) {

            throw new ValidacionException(
                    "El tipo de activo es obligatorio"
            );
        }

        if (tipo.getIdTipoActivo() == null ||
                tipo.getIdTipoActivo()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "ID obligatorio"
            );
        }

        if (tipo.getNombre() == null ||
                tipo.getNombre()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "Nombre obligatorio"
            );
        }

        if (tipo.getVidaUtil() <= 0) {

            throw new ValidacionException(
                    "Vida útil obligatoria y mayor a cero"
            );
        }

        if (tipo.getTipoDepreciacion() == null ||
                tipo.getTipoDepreciacion()
                        .getIdTipoDepreciacion() == null ||
                tipo.getTipoDepreciacion()
                        .getIdTipoDepreciacion()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "Tipo de depreciación obligatorio"
            );
        }
    }

    // ==========================================================
    // ENTITY -> DTO
    // ==========================================================

    public TipoActivoDTO entityToDTO(TipoActivo tipo) {

        return new TipoActivoDTO(
                tipo.getIdTipoActivo(),
                tipo.getNombre(),
                tipo.getVidaUtil(),
                tipo.getTipoDepreciacion() != null
                        ? tipo.getTipoDepreciacion()
                        .getIdTipoDepreciacion()
                        : "N/A"
        );
    }
}
