package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.EstadoActivoDepreciacionDTO;
import app.depreciacion_activos.entity.Activo;
import app.depreciacion_activos.entity.ActivoDepreciacion;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.ActivoRepository;
import app.depreciacion_activos.repository.EstadoActivoDepreciacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EstadoActivoDepreciacionService {

    private final ActivoRepository activoRepository;
    private final EstadoActivoDepreciacionRepository activoDepreciacionRepository;

    // ==========================================================
    // LISTAR ACTIVOS CON ESTADO DE DEPRECIACIÓN
    // ==========================================================

    public List<EstadoActivoDepreciacionDTO> listarActivosConDepreciacion() {

        return activoRepository.listarActivosParaPantalla();
    }

    // ==========================================================
    // ACTIVAR / PAUSAR DEPRECIACIÓN
    // ==========================================================

    @Transactional
    public void actualizarDepreciacion(
            List<String> idsActivosSeleccionados) {

        Set<String> idsSeleccionados =
                idsActivosSeleccionados == null
                        ? new HashSet<>()
                        : new HashSet<>(idsActivosSeleccionados);

        // ======================================================
        // VALIDAR IDS VACÍOS
        // ======================================================

        idsSeleccionados.removeIf(
                id -> id == null || id.trim().isEmpty()
        );

        List<Activo> todosActivos =
                activoRepository.findAll();

        // ======================================================
        // VALIDAR QUE LOS IDS SELECCIONADOS EXISTAN
        // ======================================================

        for (String id : idsSeleccionados) {

            boolean existe = todosActivos.stream()
                    .anyMatch(activo ->
                            activo.getIdActivo().equals(id)
                    );

            if (!existe) {

                throw new RecursoNoEncontradoException(
                        "Activo no encontrado: " + id
                );
            }
        }

        // ======================================================
        // PROCESAR ACTIVOS
        // ======================================================

        for (Activo activo : todosActivos) {

            boolean debeActivar =
                    idsSeleccionados.contains(
                            activo.getIdActivo()
                    );

            ActivoDepreciacion registro =
                    activoDepreciacionRepository
                            .findByActivo(activo)
                            .orElse(null);

            // ==================================================
            // ACTIVAR
            // ==================================================

            if (debeActivar) {

                validarConfiguracionDepreciacion(activo);

                // Crear registro si no existe
                if (registro == null) {

                    ActivoDepreciacion nuevo =
                            new ActivoDepreciacion();

                    nuevo.setIdActivoDepreciacion(
                            UUID.randomUUID().toString()
                    );

                    nuevo.setActivo(activo);

                    nuevo.setTipoDepreciacion(
                            activo.getTipoActivo()
                                    .getTipoDepreciacion()
                    );

                    nuevo.setFechaInicio(
                            LocalDate.now()
                    );

                    nuevo.setEstado("activo");

                    activoDepreciacionRepository.save(nuevo);
                }

                // Reactivar registro existente
                else if (!"activo".equals(registro.getEstado())) {

                    registro.setEstado("activo");

                    activoDepreciacionRepository.save(registro);
                }
            }

            // ==================================================
            // PAUSAR
            // ==================================================

            else {

                if (registro != null &&
                        "activo".equals(registro.getEstado())) {

                    registro.setEstado("pausado");

                    activoDepreciacionRepository.save(registro);
                }
            }
        }
    }

    // ==========================================================
    // VALIDAR CONFIGURACIÓN DE DEPRECIACIÓN
    // ==========================================================

    private void validarConfiguracionDepreciacion(
            Activo activo) {

        if (activo == null) {

            throw new ValidacionException(
                    "El activo es obligatorio."
            );
        }

        if (activo.getTipoActivo() == null) {

            throw new ValidacionException(
                    "El activo " +
                            activo.getIdActivo() +
                            " no tiene un tipo de activo asociado."
            );
        }

        if (activo.getTipoActivo()
                .getTipoDepreciacion() == null) {

            throw new ValidacionException(
                    "El tipo de activo del activo " +
                            activo.getIdActivo() +
                            " no tiene un tipo de depreciación asociado."
            );
        }
    }
}
