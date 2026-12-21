package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.CalcularDepreciacionDTO;
import app.depreciacion_activos.entity.Activo;
import app.depreciacion_activos.entity.ActivoDepreciacion;
import app.depreciacion_activos.entity.Periodo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.ActivoRepository;
import app.depreciacion_activos.repository.EstadoActivoDepreciacionRepository;
import app.depreciacion_activos.repository.PeriodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CalculoDepreciacionService {

    private final ActivoRepository activoRepo;
    private final EstadoActivoDepreciacionRepository depreciacionRepo;
    private final PeriodoRepository periodoRepo;

    // ==========================================================
    // LISTAR ACTIVOS DISPONIBLES PARA CALCULAR
    // ==========================================================

    public List<CalcularDepreciacionDTO> listarActivosActivos() {

        List<ActivoDepreciacion> registros =
                depreciacionRepo.findByEstado("activo");

        List<CalcularDepreciacionDTO> resultado =
                new ArrayList<>();

        for (ActivoDepreciacion registro : registros) {

            Activo activo = registro.getActivo();

            if (activo == null) {
                continue;
            }

            validarConfiguracion(activo);

            BigDecimal depreciacionAnual =
                    calcularDepreciacionAnual(activo);

            BigDecimal depreciacionMensual =
                    depreciacionAnual.divide(
                            BigDecimal.valueOf(12),
                            2,
                            RoundingMode.HALF_UP
                    );

            BigDecimal valorEnLibros =
                    activo.getValorAdquisicion();

            resultado.add(
                    new CalcularDepreciacionDTO(
                            activo.getIdActivo(),
                            activo.getNombre(),
                            activo.getDepartamento() != null
                                    ? activo.getDepartamento().getNombre()
                                    : "N/A",
                            activo.getTipoActivo()
                                    .getTipoDepreciacion()
                                    .getNombre(),
                            activo.getFechaAdquisicion(),
                            activo.getValorAdquisicion(),
                            activo.getValorResidual(),
                            activo.getTipoActivo().getVidaUtil(),
                            depreciacionMensual,
                            valorEnLibros
                    )
            );
        }

        return resultado;
    }

    // ==========================================================
    // CALCULAR DEPRECIACIÓN
    // ==========================================================

    public List<CalcularDepreciacionDTO> calcular(
            String idPeriodo) {

        if (idPeriodo == null ||
                idPeriodo.trim().isEmpty()) {

            throw new ValidacionException(
                    "Debe seleccionar un período."
            );
        }

        Periodo periodo =
                periodoRepo.findById(idPeriodo)
                        .orElseThrow(() ->
                                new RecursoNoEncontradoException(
                                        "Periodo no encontrado"
                                )
                        );

        if (periodo.getFechaFin()
                .isBefore(periodo.getFechaInicio())) {

            throw new ValidacionException(
                    "El período seleccionado no es válido."
            );
        }

        List<ActivoDepreciacion> registros =
                depreciacionRepo.findByEstado("activo");

        List<CalcularDepreciacionDTO> resultado =
                new ArrayList<>();

        for (ActivoDepreciacion registro : registros) {

            Activo activo = registro.getActivo();

            if (activo == null) {
                continue;
            }

            validarConfiguracion(activo);

            BigDecimal depreciacion =
                    calcularDepreciacionPeriodo(
                            activo,
                            periodo
                    );

            BigDecimal valorEnLibros =
                    activo.getValorAdquisicion()
                            .subtract(depreciacion);

            if (valorEnLibros
                    .compareTo(activo.getValorResidual()) < 0) {

                valorEnLibros =
                        activo.getValorResidual();
            }

            resultado.add(
                    new CalcularDepreciacionDTO(
                            activo.getIdActivo(),
                            activo.getNombre(),
                            activo.getDepartamento() != null
                                    ? activo.getDepartamento().getNombre()
                                    : "N/A",
                            activo.getTipoActivo()
                                    .getTipoDepreciacion()
                                    .getNombre(),
                            activo.getFechaAdquisicion(),
                            activo.getValorAdquisicion(),
                            activo.getValorResidual(),
                            activo.getTipoActivo().getVidaUtil(),
                            depreciacion,
                            valorEnLibros
                    )
            );
        }

        return resultado;
    }

    // ==========================================================
    // CÁLCULO DEL PERÍODO
    // ==========================================================

    private BigDecimal calcularDepreciacionPeriodo(
            Activo activo,
            Periodo periodo) {

        BigDecimal depreciable =
                activo.getValorAdquisicion()
                        .subtract(activo.getValorResidual());

        Integer vidaUtil =
                activo.getTipoActivo().getVidaUtil();

        if (vidaUtil == null || vidaUtil <= 0) {

            throw new ValidacionException(
                    "La vida útil del activo "
                            + activo.getIdActivo()
                            + " debe ser mayor a cero."
            );
        }

        /*
         * Depreciación lineal mensual.
         */
        BigDecimal depreciacionMensual =
                depreciable.divide(
                        BigDecimal.valueOf(vidaUtil * 12L),
                        2,
                        RoundingMode.HALF_UP
                );

        LocalDate inicio =
                periodo.getFechaInicio();

        LocalDate fin =
                periodo.getFechaFin();

        if (activo.getFechaAdquisicion()
                .isAfter(fin)) {

            return BigDecimal.ZERO;
        }

        if (activo.getFechaAdquisicion()
                .isAfter(inicio)) {

            inicio = activo.getFechaAdquisicion();
        }

        long meses =
                java.time.temporal.ChronoUnit.MONTHS
                        .between(
                                inicio.withDayOfMonth(1),
                                fin.withDayOfMonth(1)
                        ) + 1;

        if (meses <= 0) {
            return BigDecimal.ZERO;
        }

        BigDecimal resultado =
                depreciacionMensual.multiply(
                        BigDecimal.valueOf(meses)
                );

        if (resultado.compareTo(depreciable) > 0) {
            resultado = depreciable;
        }

        return resultado.setScale(
                2,
                RoundingMode.HALF_UP
        );
    }

    // ==========================================================
    // DEPRECIACIÓN ANUAL
    // ==========================================================

    private BigDecimal calcularDepreciacionAnual(
            Activo activo) {

        BigDecimal depreciable =
                activo.getValorAdquisicion()
                        .subtract(activo.getValorResidual());

        Integer vidaUtil =
                activo.getTipoActivo().getVidaUtil();

        return depreciable.divide(
                BigDecimal.valueOf(vidaUtil),
                2,
                RoundingMode.HALF_UP
        );
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarConfiguracion(
            Activo activo) {

        if (activo.getTipoActivo() == null) {

            throw new ValidacionException(
                    "El activo "
                            + activo.getIdActivo()
                            + " no tiene tipo de activo."
            );
        }

        if (activo.getTipoActivo()
                .getTipoDepreciacion() == null) {

            throw new ValidacionException(
                    "El activo "
                            + activo.getIdActivo()
                            + " no tiene tipo de depreciación."
            );
        }

        if (activo.getTipoActivo().getVidaUtil() <= 0) {

            throw new ValidacionException(
                    "El activo "
                            + activo.getIdActivo()
                            + " tiene una vida útil inválida."
            );
        }

        if (activo.getValorAdquisicion() == null ||
                activo.getValorResidual() == null) {

            throw new ValidacionException(
                    "El activo "
                            + activo.getIdActivo()
                            + " tiene valores incompletos."
            );
        }
    }
}