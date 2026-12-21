package app.depreciacion_activos.controller;

import app.depreciacion_activos.dto.EstadoActivoDepreciacionDTO;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.service.DepartamentoService;
import app.depreciacion_activos.service.EstadoActivoDepreciacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/estado-activo-depreciacion")
@RequiredArgsConstructor
public class EstadoActivoDepreciacionController {

    private final EstadoActivoDepreciacionService depreciacionService;
    private final DepartamentoService departamentoService;

// ==========================================================
// LISTAR
// ==========================================================

    @GetMapping
    public String listar(Model model) {

        List<EstadoActivoDepreciacionDTO> lista =
                depreciacionService.listarActivosConDepreciacion();

        model.addAttribute(
                "activos",
                lista
        );

        model.addAttribute(
                "departamentos",
                departamentoService.listarDepartamentos()
        );

        return "estado-activo-depreciacion/lista";
    }

// ==========================================================
// ACTIVAR / PAUSAR
// ==========================================================

    @PostMapping("/activar")
    public String activarDepreciacion(
            @RequestParam(
                    required = false,
                    name = "idsActivos"
            ) List<String> idsActivos,
            RedirectAttributes flash) {

        try {

            depreciacionService.actualizarDepreciacion(
                    idsActivos
            );

            flash.addFlashAttribute(
                    "success",
                    "Estado de depreciación actualizado correctamente."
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

        } catch (Exception e) {

            flash.addFlashAttribute(
                    "error",
                    "Ocurrió un error al actualizar la depreciación: "
                            + e.getMessage()
            );
        }

        return "redirect:/estado-activo-depreciacion";
    }

}
