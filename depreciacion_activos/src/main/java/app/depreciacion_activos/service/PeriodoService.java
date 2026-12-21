package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.PeriodoDTO;
import app.depreciacion_activos.entity.Periodo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.PeriodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PeriodoService {

    private final PeriodoRepository periodoRepo;

    // ==========================================================
    // LISTAR
    // ==========================================================

    public List<PeriodoDTO> listarPeriodos() {

        return periodoRepo.findAll().stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================================
    // CREAR
    // ==========================================================

    public PeriodoDTO guardarPeriodo(Periodo periodo) {

        validarPeriodo(periodo);

        // No permitir ID duplicado al crear
        if (periodoRepo.existsById(periodo.getIdPeriodo())) {

            throw new ValidacionException(
                    "Ya existe un periodo registrado con el ID: "
                            + periodo.getIdPeriodo()
            );
        }

        Periodo saved =
                periodoRepo.save(periodo);

        return entityToDTO(saved);
    }

    // ==========================================================
    // EDITAR
    // ==========================================================

    public PeriodoDTO actualizarPeriodo(Periodo periodo) {

        validarPeriodo(periodo);

        Periodo existente =
                periodoRepo.findById(
                        periodo.getIdPeriodo()
                ).orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Periodo no encontrado"
                        )
                );

        existente.setFechaInicio(
                periodo.getFechaInicio()
        );

        existente.setFechaFin(
                periodo.getFechaFin()
        );

        existente.setDescripcion(
                periodo.getDescripcion()
        );

        Periodo actualizado =
                periodoRepo.save(existente);

        return entityToDTO(actualizado);
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    public void eliminarPeriodo(String id) {

        if (!periodoRepo.existsById(id)) {

            throw new RecursoNoEncontradoException(
                    "Periodo no encontrado"
            );
        }

        periodoRepo.deleteById(id);
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarPeriodo(Periodo p) {

        if (p == null) {

            throw new ValidacionException(
                    "El periodo es obligatorio"
            );
        }

        if (p.getIdPeriodo() == null ||
                p.getIdPeriodo().trim().isEmpty()) {

            throw new ValidacionException(
                    "ID obligatorio"
            );
        }

        if (p.getFechaInicio() == null) {

            throw new ValidacionException(
                    "Fecha inicio obligatoria"
            );
        }

        if (p.getFechaFin() == null) {

            throw new ValidacionException(
                    "Fecha fin obligatoria"
            );
        }

        if (p.getFechaFin()
                .isBefore(p.getFechaInicio())) {

            throw new ValidacionException(
                    "Fecha fin no puede ser anterior a fecha inicio"
            );
        }

        if (p.getDescripcion() == null ||
                p.getDescripcion().trim().isEmpty()) {

            throw new ValidacionException(
                    "Descripción obligatoria"
            );
        }
    }

    // ==========================================================
    // ENTITY -> DTO
    // ==========================================================

    private PeriodoDTO entityToDTO(Periodo p) {

        return new PeriodoDTO(
                p.getIdPeriodo(),
                p.getFechaInicio(),
                p.getFechaFin(),
                p.getDescripcion()
        );
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================

    public Periodo getPeriodoById(String id) {

        return periodoRepo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Periodo no encontrado"
                        )
                );
    }
}
