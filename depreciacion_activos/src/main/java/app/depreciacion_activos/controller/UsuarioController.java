package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.UsuarioDTO;
import app.depreciacion_activos.entity.Usuario;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.DepartamentoService;
import app.depreciacion_activos.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final DepartamentoService departamentoService;

    // ==========================================================
    // LISTAR
    // ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<UsuarioDTO> lista =
                usuarioService.listarUsuarios();

        model.addAttribute(
                "usuarios",
                lista
        );

        return "usuarios/lista";
    }

    // ==========================================================
    // NUEVO
    // ==========================================================

    @GetMapping("/nuevo")
    public String nuevoFormulario(Model model) {

        model.addAttribute(
                "usuario",
                new Usuario()
        );

        cargarDepartamentos(model);

        return "usuarios/form";
    }

    // ==========================================================
    // GUARDAR / CREAR
    // ==========================================================

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute("usuario") Usuario usuario,
            RedirectAttributes flash,
            Model model) {

        try {

            usuarioService.guardarUsuario(usuario);

            flash.addFlashAttribute(
                    "success",
                    "Usuario registrado correctamente."
            );

            return "redirect:/usuarios";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "usuario",
                    usuario
            );

            cargarDepartamentos(model);

            return "usuarios/form";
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

            Usuario usuario =
                    usuarioService.getUsuarioById(id);

            model.addAttribute(
                    "usuario",
                    usuario
            );

            cargarDepartamentos(model);

            return "usuarios/form";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/usuarios";
        }
    }

    // ==========================================================
    // ACTUALIZAR
    // ==========================================================

    @PostMapping("/actualizar")
    public String actualizar(
            @ModelAttribute("usuario") Usuario usuario,
            RedirectAttributes flash,
            Model model) {

        try {

            usuarioService.actualizarUsuario(usuario);

            flash.addFlashAttribute(
                    "success",
                    "Usuario actualizado correctamente."
            );

            return "redirect:/usuarios";

        } catch (ValidacionException e) {

            model.addAttribute(
                    "error",
                    e.getMessage()
            );

            model.addAttribute(
                    "usuario",
                    usuario
            );

            cargarDepartamentos(model);

            return "usuarios/form";

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/usuarios";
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

            usuarioService.eliminarUsuario(id);

            flash.addFlashAttribute(
                    "success",
                    "Usuario eliminado correctamente."
            );

        } catch (ValidacionException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

        } catch (RecursoNoEncontradoException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/usuarios";
    }

    // ==========================================================
    // CARGAR DEPARTAMENTOS
    // ==========================================================

    private void cargarDepartamentos(Model model) {

        model.addAttribute(
                "departamentos",
                departamentoService.listarDepartamentos()
        );
    }
}
