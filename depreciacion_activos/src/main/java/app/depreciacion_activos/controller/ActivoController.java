package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.ActivoDTO;
import app.depreciacion_activos.entity.Activo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.ActivoService;
import app.depreciacion_activos.service.DepartamentoService;
import app.depreciacion_activos.service.TipoActivoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/activos")
@RequiredArgsConstructor
public class ActivoController {

    private final ActivoService activoService;
    private final DepartamentoService departamentoService;
    private final TipoActivoService tipoActivoService;

    // ==========================================================
    // LISTAR
    // ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<ActivoDTO> lista =
                activoService.listarActivos();

        model.addAttribute("activos", lista);

        return "activos/lista";
    }

    // ==========================================================
    // NUEVO
    // ==========================================================

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {

        model.addAttribute(
                "activo",
                new Activo()
        );

        cargarListasParaFormulario(model);

        return "activos/form";
    }

    // ==========================================================
    // GUARDAR
    // ==========================================================

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("activo") Activo activo,
            RedirectAttributes flash,
            Model model) {

        try {

            activoService.guardarActivo(activo);

            flash.addFlashAttribute(
                    "success",
                    "Activo guardado exitosamente."
            );

            return "redirect:/activos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "activo",
                    activo
            );

            cargarListasParaFormulario(model);

            return "activos/form";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Ocurrió un error al guardar el activo: "
                            + e.getMessage()
            );

            model.addAttribute(
                    "activo",
                    activo
            );

            cargarListasParaFormulario(model);

            return "activos/form";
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

            Activo activo = activoService.getActivoById(id);

            model.addAttribute("activo", activo);

            cargarListasParaFormulario(model);

            return "activos/editar";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/activos";
        }
    }

    // ==========================================================
    // ACTUALIZAR
    // ==========================================================

    @PostMapping("/actualizar")
    public String actualizar(
            @ModelAttribute("activo") Activo activo,
            RedirectAttributes flash,
            Model model) {

        try {

            activoService.actualizarActivo(activo);

            flash.addFlashAttribute(
                    "success",
                    "Activo actualizado correctamente."
            );

            return "redirect:/activos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "activo",
                    activo
            );

            cargarListasParaFormulario(model);

            return "activos/editar";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/activos";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Ocurrió un error al actualizar el activo: "
                            + e.getMessage()
            );

            model.addAttribute(
                    "activo",
                    activo
            );

            cargarListasParaFormulario(model);

            return "activos/editar";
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

            activoService.eliminarActivo(id);

            flash.addFlashAttribute(
                    "success",
                    "Activo eliminado correctamente."
            );

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

        } catch (Exception e) {

            flash.addFlashAttribute(
                    "error",
                    "No se pudo eliminar el activo: "
                            + e.getMessage()
            );
        }

        return "redirect:/activos";
    }

    // ==========================================================
    // CARGAR COMBOS
    // ==========================================================

    private void cargarListasParaFormulario(Model model) {

        model.addAttribute(
                "departamentos",
                departamentoService.listarDepartamentos()
        );

        model.addAttribute(
                "tiposActivos",
                tipoActivoService.listarTipos()
        );
    }
}
