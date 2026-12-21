package app.depreciacion_activos.exception;

import app.depreciacion_activos.service.LogService;
import lombok.RequiredArgsConstructor;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final LogService logService;

    // Errores de validación
    @ExceptionHandler(ValidacionException.class)
    public String manejarValidacion(
            ValidacionException e,
            Model model) {

        model.addAttribute(
                "error",
                e.getMessage()
        );

        return "error/error";
    }

    // Recurso no encontrado
    @ExceptionHandler(RecursoNoEncontradoException.class)
    public String manejarRecursoNoEncontrado(
            RecursoNoEncontradoException e,
            Model model) {

        model.addAttribute(
                "error",
                e.getMessage()
        );

        return "error/error";
    }

    // Cualquier error inesperado del sistema
    @ExceptionHandler(Exception.class)
    public String manejarErrorGeneral(
            Exception e,
            Model model) {

        logService.registrarError(
                "Ocurrió un error en el sistema",
                e
        );

        model.addAttribute(
                "error",
                "Ocurrió un error. Intente nuevamente."
        );

        return "error/error";
    }
}