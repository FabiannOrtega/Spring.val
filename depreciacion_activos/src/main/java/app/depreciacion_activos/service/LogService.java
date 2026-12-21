package app.depreciacion_activos.service;

import app.depreciacion_activos.entity.Log;
import app.depreciacion_activos.repository.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LogService {

    private final LogRepository logRepository;

    public void registrarError(String mensaje, Exception e) {

        Log log = new Log();

        log.setFechaHora(LocalDateTime.now());
        log.setMensaje(mensaje);
        log.setDetalleTecnico(e.toString());

        logRepository.save(log);
    }
}