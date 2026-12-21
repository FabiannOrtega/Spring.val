package app.depreciacion_activos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SesionController {

    @GetMapping("/login")
    public String mostrarLogin() {
        return "sesion/inicio";
    }
}