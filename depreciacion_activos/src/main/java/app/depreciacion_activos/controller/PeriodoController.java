package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.PeriodoDTO;
import app.depreciacion_activos.entity.Periodo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.PeriodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/periodos")
@RequiredArgsConstructor
public class PeriodoController {

    private final PeriodoService periodoService;

    // ==========================================================
    // LISTAR
    // ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<PeriodoDTO> lista =
                periodoService.listarPeriodos();

        model.addAttribute(
                "periodos",
                lista
        );

        return "periodos/lista";
    }

    // ==========================================================
    // NUEVO
    // ==========================================================

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {

        model.addAttribute(
                "periodo",
                new Periodo()
        );

        return "periodos/form";
    }

    // ==========================================================
    // GUARDAR
    // ==========================================================

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("periodo") Periodo periodo,
            RedirectAttributes flash,
            Model model) {

        try {

            periodoService.guardarPeriodo(periodo);

            flash.addFlashAttribute(
                    "success",
                    "Periodo guardado correctamente."
            );

            return "redirect:/periodos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "periodo",
                    periodo
            );

            return "periodos/form";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Ocurrió un error al guardar el periodo."
            );

            model.addAttribute(
                    "periodo",
                    periodo
            );

            return "periodos/form";
        }
    }

    // ==========================================================
    // FORMULARIO EDITAR
    // ==========================================================

    @GetMapping("/editar/{id}")
    public String editarFormulario(
            @PathVariable String id,
            Model model,
            RedirectAttributes flash) {

        try {

            Periodo periodo =
                    periodoService.getPeriodoById(id);

            model.addAttribute(
                    "periodo",
                    periodo
            );

            return "periodos/editar";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/periodos";
        }
    }

    // ==========================================================
    // ACTUALIZAR
    // ==========================================================

    @PostMapping("/actualizar")
    public String actualizar(
            @ModelAttribute("periodo") Periodo periodo,
            RedirectAttributes flash,
            Model model) {

        try {

            periodoService.actualizarPeriodo(periodo);

            flash.addFlashAttribute(
                    "success",
                    "Periodo actualizado correctamente."
            );

            return "redirect:/periodos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "periodo",
                    periodo
            );

            return "periodos/editar";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/periodos";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Ocurrió un error al actualizar el periodo."
            );

            model.addAttribute(
                    "periodo",
                    periodo
            );

            return "periodos/editar";
        }
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    @GetMapping("/eliminar/{id}")
    public String eliminar(
            @PathVariable String id,
            RedirectAttributes flash) {

        try {

            periodoService.eliminarPeriodo(id);

            flash.addFlashAttribute(
                    "success",
                    "Periodo eliminado correctamente."
            );

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

        } catch (ValidacionException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

        } catch (Exception e) {

            flash.addFlashAttribute(
                    "error",
                    "No se pudo eliminar el periodo."
            );
        }

        return "redirect:/periodos";
    }
}
