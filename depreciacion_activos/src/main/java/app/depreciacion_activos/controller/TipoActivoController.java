package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.TipoActivoDTO;
import app.depreciacion_activos.entity.TipoActivo;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.TipoActivoService;
import app.depreciacion_activos.service.TipoDepreciacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/tipos-activos")
@RequiredArgsConstructor
public class TipoActivoController {

    private final TipoActivoService tipoActivoService;
    private final TipoDepreciacionService tipoDepreciacionService;

    // ==========================================================
    // LISTAR
    // ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<TipoActivoDTO> lista =
                tipoActivoService.listarTipos();

        model.addAttribute(
                "tiposActivos",
                lista
        );

        return "tipos-activos/lista";
    }

    // ==========================================================
    // NUEVO
    // ==========================================================

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {

        model.addAttribute(
                "tipoActivo",
                new TipoActivo()
        );

        // Indica al formulario que estamos CREANDO
        model.addAttribute(
                "editar",
                false
        );

        cargarCombos(model);

        return "tipos-activos/form";
    }

    // ==========================================================
    // GUARDAR NUEVO
    // ==========================================================

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("tipoActivo") TipoActivo tipoActivo,
            RedirectAttributes flash,
            Model model) {

        try {

            tipoActivoService.guardarTipo(tipoActivo);

            flash.addFlashAttribute(
                    "success",
                    "Tipo de activo guardado correctamente."
            );

            return "redirect:/tipos-activos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "tipoActivo",
                    tipoActivo
            );

            model.addAttribute(
                    "editar",
                    false
            );

            cargarCombos(model);

            return "tipos-activos/form";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "No se pudo guardar el tipo de activo."
            );

            model.addAttribute(
                    "tipoActivo",
                    tipoActivo
            );

            model.addAttribute(
                    "editar",
                    false
            );

            cargarCombos(model);

            return "tipos-activos/form";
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

            TipoActivo tipoActivo =
                    tipoActivoService.getTipoById(id);

            model.addAttribute(
                    "tipoActivo",
                    tipoActivo
            );

            // Indica al formulario que estamos EDITANDO
            model.addAttribute(
                    "editar",
                    true
            );

            cargarCombos(model);

            return "tipos-activos/form";

        } catch (RecursoNoEncontradoException |
                 ValidacionException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/tipos-activos";
        }
    }

    // ==========================================================
    // ACTUALIZAR
    // ==========================================================

    @PostMapping("/actualizar")
    public String actualizar(
            @ModelAttribute("tipoActivo") TipoActivo tipoActivo,
            RedirectAttributes flash,
            Model model) {

        try {

            tipoActivoService.actualizarTipo(tipoActivo);

            flash.addFlashAttribute(
                    "success",
                    "Tipo de activo actualizado correctamente."
            );

            return "redirect:/tipos-activos";

        } catch (ValidacionException |
                 RecursoNoEncontradoException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "tipoActivo",
                    tipoActivo
            );

            model.addAttribute(
                    "editar",
                    true
            );

            cargarCombos(model);

            return "tipos-activos/form";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "No se pudo actualizar el tipo de activo."
            );

            model.addAttribute(
                    "tipoActivo",
                    tipoActivo
            );

            model.addAttribute(
                    "editar",
                    true
            );

            cargarCombos(model);

            return "tipos-activos/form";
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

            tipoActivoService.eliminarTipo(id);

            flash.addFlashAttribute(
                    "success",
                    "Tipo de activo eliminado correctamente."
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
                    "No se pudo eliminar el tipo de activo."
            );
        }

        return "redirect:/tipos-activos";
    }

    // ==========================================================
    // CARGAR COMBOS
    // ==========================================================

    private void cargarCombos(Model model) {

        model.addAttribute(
                "tiposDepreciacion",
                tipoDepreciacionService
                        .listarTipoDepreciacion()
        );
    }
}
