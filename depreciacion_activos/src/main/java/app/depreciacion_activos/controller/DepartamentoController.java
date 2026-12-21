package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.DepartamentoDTO;
import app.depreciacion_activos.entity.Departamento;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.DepartamentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    // ==========================================================
    // LISTAR
    // ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<DepartamentoDTO> lista =
                departamentoService.listarDepartamentos();

        model.addAttribute(
                "departamentos",
                lista
        );

        return "departamentos/lista";
    }

    // ==========================================================
    // NUEVO
    // ==========================================================

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {

        model.addAttribute(
                "departamento",
                new Departamento()
        );

        return "departamentos/form";
    }

    // ==========================================================
    // GUARDAR NUEVO
    // ==========================================================

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("departamento") Departamento departamento,
            RedirectAttributes flash,
            Model model) {

        try {

            departamentoService.guardarDepartamento(
                    departamento
            );

            flash.addFlashAttribute(
                    "success",
                    "Departamento guardado correctamente."
            );

            return "redirect:/departamentos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "departamento",
                    departamento
            );

            return "departamentos/form";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Ocurrió un error al guardar el departamento: "
                            + e.getMessage()
            );

            model.addAttribute(
                    "departamento",
                    departamento
            );

            return "departamentos/form";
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

            Departamento departamento =
                    departamentoService.getDepartamentoById(id);

            model.addAttribute(
                    "departamento",
                    departamento
            );

            return "departamentos/editar";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/departamentos";
        }
    }

    // ==========================================================
    // ACTUALIZAR
    // ==========================================================

    @PostMapping("/actualizar")
    public String actualizar(
            @ModelAttribute("departamento") Departamento departamento,
            RedirectAttributes flash,
            Model model) {

        try {

            departamentoService.actualizarDepartamento(
                    departamento
            );

            flash.addFlashAttribute(
                    "success",
                    "Departamento actualizado correctamente."
            );

            return "redirect:/departamentos";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "departamento",
                    departamento
            );

            return "departamentos/editar";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/departamentos";

        } catch (Exception e) {

            model.addAttribute(
                    "error",
                    "Ocurrió un error al actualizar el departamento: "
                            + e.getMessage()
            );

            model.addAttribute(
                    "departamento",
                    departamento
            );

            return "departamentos/editar";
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

            departamentoService.eliminarDepartamento(id);

            flash.addFlashAttribute(
                    "success",
                    "Departamento eliminado correctamente."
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
                    "No se pudo eliminar el departamento: "
                            + e.getMessage()
            );
        }

        return "redirect:/departamentos";
    }
}
