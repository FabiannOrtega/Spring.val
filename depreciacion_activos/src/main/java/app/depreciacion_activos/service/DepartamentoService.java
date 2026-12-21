package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.DepartamentoDTO;
import app.depreciacion_activos.entity.Departamento;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.ActivoRepository;
import app.depreciacion_activos.repository.DepartamentoRepository;
import app.depreciacion_activos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DepartamentoService {

    private final DepartamentoRepository departamentoRepo;
    private final ActivoRepository activoRepo;
    private final UsuarioRepository usuarioRepo;

    // ==========================================================
    // LISTAR
    // ==========================================================

    public List<DepartamentoDTO> listarDepartamentos() {

        return departamentoRepo.findAll().stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================================
    // CREAR
    // ==========================================================

    public DepartamentoDTO guardarDepartamento(
            Departamento departamento) {

        validarDepartamento(departamento);

        if (departamentoRepo.existsById(
                departamento.getIdDepartamento())) {

            throw new ValidacionException(
                    "Ya existe un departamento registrado con el ID: "
                            + departamento.getIdDepartamento()
            );
        }

        Departamento saved =
                departamentoRepo.save(departamento);

        return entityToDTO(saved);
    }

    // ==========================================================
    // EDITAR
    // ==========================================================

    public DepartamentoDTO actualizarDepartamento(
            Departamento departamento) {

        validarDepartamento(departamento);

        Departamento existente =
                departamentoRepo.findById(
                        departamento.getIdDepartamento()
                ).orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Departamento no encontrado"
                        )
                );

        existente.setNombre(departamento.getNombre());
        existente.setDescripcion(departamento.getDescripcion());

        Departamento actualizado =
                departamentoRepo.save(existente);

        return entityToDTO(actualizado);
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    public void eliminarDepartamento(String id) {

        if (!departamentoRepo.existsById(id)) {

            throw new RecursoNoEncontradoException(
                    "Departamento no encontrado"
            );
        }

        // Verificar activos asociados
        if (!activoRepo
                .findByDepartamentoIdDepartamento(id)
                .isEmpty()) {

            throw new ValidacionException(
                    "No se puede eliminar: existen activos asociados a este departamento."
            );
        }

        // Verificar usuarios asociados
        if (usuarioRepo
                .existsByDepartamento_IdDepartamento(id)) {

            throw new ValidacionException(
                    "No se puede eliminar: existen usuarios asociados a este departamento."
            );
        }

        departamentoRepo.deleteById(id);
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarDepartamento(
            Departamento departamento) {

        if (departamento == null) {

            throw new ValidacionException(
                    "El departamento es obligatorio"
            );
        }

        if (departamento.getIdDepartamento() == null ||
                departamento.getIdDepartamento()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "ID obligatorio"
            );
        }

        if (departamento.getNombre() == null ||
                departamento.getNombre()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "Nombre obligatorio"
            );
        }
    }

    // ==========================================================
    // ENTITY -> DTO
    // ==========================================================

    public DepartamentoDTO entityToDTO(
            Departamento departamento) {

        return new DepartamentoDTO(
                departamento.getIdDepartamento(),
                departamento.getNombre(),
                departamento.getDescripcion()
        );
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================

    public Departamento getDepartamentoById(String id) {

        return departamentoRepo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Departamento no encontrado"
                        )
                );
    }
}
