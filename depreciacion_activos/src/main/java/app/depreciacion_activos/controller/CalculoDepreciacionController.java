package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.CalcularDepreciacionDTO;
import app.depreciacion_activos.dto.PeriodoDTO;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.CalculoDepreciacionService;
import app.depreciacion_activos.service.PeriodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/calcular-depreciacion")
@RequiredArgsConstructor
public class CalculoDepreciacionController {

    private final CalculoDepreciacionService calculoService;
    private final PeriodoService periodoService;

    // ==========================================================
    // PANTALLA PRINCIPAL
    // ==========================================================

    @GetMapping
    public String mostrarPantalla(
            Model model) {

        List<CalcularDepreciacionDTO> activos =
                calculoService.listarActivosActivos();

        List<PeriodoDTO> periodos =
                periodoService.listarPeriodos();

        model.addAttribute(
                "activos",
                activos
        );

        model.addAttribute(
                "periodos",
                periodos
        );

        return "calcular-depreciacion/lista";
    }

    // ==========================================================
    // CALCULAR
    // ==========================================================

    @PostMapping("/calcular")
    public String calcular(
            @RequestParam("idPeriodo") String idPeriodo,
            Model model,
            RedirectAttributes flash) {

        try {

            List<CalcularDepreciacionDTO> resultado =
                    calculoService.calcular(idPeriodo);

            List<PeriodoDTO> periodos =
                    periodoService.listarPeriodos();

            model.addAttribute(
                    "activos",
                    resultado
            );

            model.addAttribute(
                    "periodos",
                    periodos
            );

            model.addAttribute(
                    "periodoSeleccionado",
                    idPeriodo
            );

            model.addAttribute(
                    "success",
                    "Depreciación calculada correctamente."
            );

            return "calcular-depreciacion/lista";

        } catch (ValidacionException |
                 RecursoNoEncontradoException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "activos",
                    calculoService.listarActivosActivos()
            );

            model.addAttribute(
                    "periodos",
                    periodoService.listarPeriodos()
            );

            model.addAttribute(
                    "periodoSeleccionado",
                    idPeriodo
            );

            return "calcular-depreciacion/lista";
        }
    }
}