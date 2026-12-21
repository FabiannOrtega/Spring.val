package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.ActivoDTO;
import app.depreciacion_activos.entity.Activo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.ActivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivoService {

    private final ActivoRepository activoRepo;

    public List<ActivoDTO> listarActivos() {

        return activoRepo.findAll().stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================================
    // CREAR
    // ==========================================================

    public ActivoDTO guardarActivo(Activo activo) {

        validarActivo(activo);

        if (activoRepo.existsById(activo.getIdActivo())) {

            throw new ValidacionException(
                    "Ya existe un activo registrado con el ID: "
                            + activo.getIdActivo()
            );
        }

        Activo saved = activoRepo.save(activo);

        return entityToDTO(saved);
    }

    // ==========================================================
    // EDITAR
    // ==========================================================

    public ActivoDTO actualizarActivo(Activo activo) {

        validarActivo(activo);

        Activo existente = activoRepo.findById(activo.getIdActivo())
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Activo no encontrado"
                        )
                );

        existente.setNombre(activo.getNombre());
        existente.setDescripcion(activo.getDescripcion());
        existente.setFechaAdquisicion(activo.getFechaAdquisicion());
        existente.setValorAdquisicion(activo.getValorAdquisicion());
        existente.setValorResidual(activo.getValorResidual());
        existente.setDepartamento(activo.getDepartamento());
        existente.setTipoActivo(activo.getTipoActivo());

        Activo actualizado = activoRepo.save(existente);

        return entityToDTO(actualizado);
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    public void eliminarActivo(String id) {

        if (!activoRepo.existsById(id)) {

            throw new RecursoNoEncontradoException(
                    "Activo no encontrado"
            );
        }

        activoRepo.deleteById(id);
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarActivo(Activo activo) {

        if (activo == null) {

            throw new ValidacionException(
                    "El activo es obligatorio"
            );
        }

        if (activo.getIdActivo() == null ||
                activo.getIdActivo().trim().isEmpty()) {

            throw new ValidacionException(
                    "ID obligatorio"
            );
        }

        if (activo.getNombre() == null ||
                activo.getNombre().trim().isEmpty()) {

            throw new ValidacionException(
                    "Nombre obligatorio"
            );
        }

        if (activo.getValorAdquisicion() == null ||
                activo.getValorAdquisicion()
                        .compareTo(BigDecimal.ZERO) <= 0) {

            throw new ValidacionException(
                    "Valor adquisición obligatorio y debe ser mayor a 0"
            );
        }

        if (activo.getValorResidual() == null) {

            throw new ValidacionException(
                    "Valor residual obligatorio"
            );
        }

        if (activo.getValorResidual()
                .compareTo(BigDecimal.ZERO) < 0) {

            throw new ValidacionException(
                    "El valor residual no puede ser negativo"
            );
        }

        if (activo.getValorResidual()
                .compareTo(activo.getValorAdquisicion()) > 0) {

            throw new ValidacionException(
                    "El valor residual no puede ser mayor al valor de adquisición"
            );
        }

        if (activo.getDepartamento() == null ||
                activo.getDepartamento().getIdDepartamento() == null ||
                activo.getDepartamento()
                        .getIdDepartamento()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "Departamento obligatorio"
            );
        }

        if (activo.getTipoActivo() == null ||
                activo.getTipoActivo().getIdTipoActivo() == null ||
                activo.getTipoActivo()
                        .getIdTipoActivo()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "Tipo de activo obligatorio"
            );
        }

        if (activo.getFechaAdquisicion() == null) {

            throw new ValidacionException(
                    "Fecha adquisición obligatoria"
            );
        }
    }

    // ==========================================================
    // ENTITY -> DTO
    // ==========================================================

    public ActivoDTO entityToDTO(Activo activo) {

        return new ActivoDTO(
                activo.getIdActivo(),
                activo.getNombre(),
                activo.getDescripcion(),
                activo.getFechaAdquisicion(),
                activo.getValorAdquisicion(),
                activo.getValorResidual(),
                activo.getDepartamento() != null
                        ? activo.getDepartamento().getNombre()
                        : "N/A",
                activo.getTipoActivo() != null
                        ? activo.getTipoActivo().getNombre()
                        : "N/A"
        );
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================

    public Activo getActivoById(String id) {

        return activoRepo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Activo no encontrado"
                        )
                );
    }
}
