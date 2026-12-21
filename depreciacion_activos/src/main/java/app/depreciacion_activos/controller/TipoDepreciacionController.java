package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.TipoDepreciacionDTO;
import app.depreciacion_activos.entity.TipoDepreciacion;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.TipoDepreciacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/tipos-depreciacion")
@RequiredArgsConstructor
public class TipoDepreciacionController {

    private final TipoDepreciacionService tipoDepreciacionService;

    // ==========================================================
    // LISTAR
    // ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<TipoDepreciacionDTO> lista =
                tipoDepreciacionService.listarTipoDepreciacion();

        model.addAttribute(
                "tipoDepreciacion",
                lista
        );

        return "tipos-depreciacion/lista";
    }

    // ==========================================================
    // NUEVO
    // ==========================================================

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {

        model.addAttribute(
                "tipoDepreciacion",
                new TipoDepreciacion()
        );

        return "tipos-depreciacion/form";
    }

    // ==========================================================
    // GUARDAR NUEVO
    // ==========================================================

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("tipoDepreciacion")
            TipoDepreciacion tipoDepreciacion,
            RedirectAttributes flash,
            Model model) {

        try {

            tipoDepreciacionService.guardarTipoDepreciacion(
                    tipoDepreciacion
            );

            flash.addFlashAttribute(
                    "success",
                    "El tipo de depreciación se guardó correctamente."
            );

            return "redirect:/tipos-depreciacion";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "tipoDepreciacion",
                    tipoDepreciacion
            );

            return "tipos-depreciacion/form";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "No se pudo guardar el tipo de depreciación."
            );

            model.addAttribute(
                    "tipoDepreciacion",
                    tipoDepreciacion
            );

            return "tipos-depreciacion/form";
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

            TipoDepreciacion tipoDepreciacion =
                    tipoDepreciacionService.getTipoDepreciacionById(id);

            model.addAttribute(
                    "tipoDepreciacion",
                    tipoDepreciacion
            );

            return "tipos-depreciacion/editar";

        } catch (RecursoNoEncontradoException |
                 ValidacionException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/tipos-depreciacion";
        }
    }

    // ==========================================================
    // ACTUALIZAR
    // ==========================================================

    @PostMapping("/actualizar")
    public String actualizar(
            @ModelAttribute("tipoDepreciacion")
            TipoDepreciacion tipoDepreciacion,
            RedirectAttributes flash,
            Model model) {

        try {

            tipoDepreciacionService.actualizarTipoDepreciacion(
                    tipoDepreciacion
            );

            flash.addFlashAttribute(
                    "success",
                    "El tipo de depreciación se actualizó correctamente."
            );

            return "redirect:/tipos-depreciacion";

        } catch (ValidacionException |
                 RecursoNoEncontradoException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "tipoDepreciacion",
                    tipoDepreciacion
            );

            return "tipos-depreciacion/editar";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "No se pudo actualizar el tipo de depreciación."
            );

            model.addAttribute(
                    "tipoDepreciacion",
                    tipoDepreciacion
            );

            return "tipos-depreciacion/editar";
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

            tipoDepreciacionService.eliminarTipoDepreciacion(id);

            flash.addFlashAttribute(
                    "success",
                    "Tipo de depreciación eliminado correctamente."
            );

        } catch (ValidacionException |
                 RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

        } catch (Exception e) {

            flash.addFlashAttribute(
                    "error",
                    "No se pudo eliminar el tipo de depreciación."
            );
        }

        return "redirect:/tipos-depreciacion";
    }
}
