package app.depreciacion_activos.service;

import app.depreciacion_activos.dto.UsuarioDTO;
import app.depreciacion_activos.entity.Usuario;
import app.depreciacion_activos.exception.RecursoNoEncontradoException;
import app.depreciacion_activos.exception.ValidacionException;
import app.depreciacion_activos.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;

    // ==========================================================
    // LISTAR
    // ==========================================================

    public List<UsuarioDTO> listarUsuarios() {

        return usuarioRepo.findAll()
                .stream()
                .map(this::entityToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================================
    // CREAR
    // ==========================================================

    public UsuarioDTO guardarUsuario(Usuario usuario) {

        validarUsuario(usuario);

        // ------------------------------------------------------
        // Verificar ID duplicado
        // ------------------------------------------------------

        if (usuarioRepo.existsById(usuario.getIdUsuario())) {

            throw new ValidacionException(
                    "Ya existe un usuario registrado con el ID: "
                            + usuario.getIdUsuario()
            );
        }

        // ------------------------------------------------------
        // Verificar correo duplicado
        // ------------------------------------------------------

        if (usuarioRepo.findByEmail(usuario.getEmail()).isPresent()) {

            throw new ValidacionException(
                    "El correo electrónico '"
                            + usuario.getEmail()
                            + "' ya está en uso."
            );
        }

        // ------------------------------------------------------
        // Encriptar contraseña
        // ------------------------------------------------------

        if (usuario.getPassword() == null ||
                usuario.getPassword().trim().isEmpty()) {

            throw new ValidacionException(
                    "La contraseña es obligatoria"
            );
        }

        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword())
        );

        Usuario saved = usuarioRepo.save(usuario);

        return entityToDTO(saved);
    }

    // ==========================================================
    // EDITAR
    // ==========================================================

    public UsuarioDTO actualizarUsuario(Usuario usuario) {

        validarUsuario(usuario);

        // ------------------------------------------------------
        // Buscar usuario existente
        // ------------------------------------------------------

        Usuario existente = usuarioRepo.findById(
                usuario.getIdUsuario()
        ).orElseThrow(() ->
                new RecursoNoEncontradoException(
                        "Usuario no encontrado con ID: "
                                + usuario.getIdUsuario()
                )
        );

        // ------------------------------------------------------
        // Verificar correo duplicado
        // ------------------------------------------------------

        usuarioRepo.findByEmail(usuario.getEmail())
                .ifPresent(usuarioConEmail -> {

                    if (!usuarioConEmail.getIdUsuario()
                            .equals(usuario.getIdUsuario())) {

                        throw new ValidacionException(
                                "El correo electrónico '"
                                        + usuario.getEmail()
                                        + "' ya está en uso."
                        );
                    }
                });

        // ------------------------------------------------------
        // Actualizar datos
        // ------------------------------------------------------

        existente.setNombre(usuario.getNombre());
        existente.setPrimerApellido(usuario.getPrimerApellido());
        existente.setSegundoApellido(usuario.getSegundoApellido());
        existente.setEmail(usuario.getEmail());
        existente.setDepartamento(usuario.getDepartamento());

        // ------------------------------------------------------
        // Contraseña
        //
        // Si viene vacía, conservamos la contraseña anterior.
        // Si viene una nueva, la encriptamos.
        // ------------------------------------------------------

        if (usuario.getPassword() != null &&
                !usuario.getPassword().trim().isEmpty()) {

            existente.setPassword(
                    passwordEncoder.encode(usuario.getPassword())
            );
        }

        Usuario actualizado = usuarioRepo.save(existente);

        return entityToDTO(actualizado);
    }

    // ==========================================================
    // ELIMINAR
    // ==========================================================

    public void eliminarUsuario(String id) {

        if (id == null || id.trim().isEmpty()) {

            throw new ValidacionException(
                    "El ID de usuario es obligatorio"
            );
        }

        if (!usuarioRepo.existsById(id)) {

            throw new RecursoNoEncontradoException(
                    "Usuario no encontrado"
            );
        }

        usuarioRepo.deleteById(id);
    }

    // ==========================================================
    // VALIDACIONES
    // ==========================================================

    private void validarUsuario(Usuario usuario) {

        if (usuario == null) {

            throw new ValidacionException(
                    "El usuario es obligatorio"
            );
        }

        // ------------------------------------------------------
        // ID
        // ------------------------------------------------------

        if (usuario.getIdUsuario() == null ||
                usuario.getIdUsuario().trim().isEmpty()) {

            throw new ValidacionException(
                    "El ID de usuario es obligatorio"
            );
        }

        // ------------------------------------------------------
        // Nombre
        // ------------------------------------------------------

        if (usuario.getNombre() == null ||
                usuario.getNombre().trim().isEmpty()) {

            throw new ValidacionException(
                    "El nombre es obligatorio"
            );
        }

        // ------------------------------------------------------
        // Primer apellido
        // ------------------------------------------------------

        if (usuario.getPrimerApellido() == null ||
                usuario.getPrimerApellido().trim().isEmpty()) {

            throw new ValidacionException(
                    "El primer apellido es obligatorio"
            );
        }

        // ------------------------------------------------------
        // Segundo apellido
        // ------------------------------------------------------

        if (usuario.getSegundoApellido() == null ||
                usuario.getSegundoApellido().trim().isEmpty()) {

            throw new ValidacionException(
                    "El segundo apellido es obligatorio"
            );
        }

        // ------------------------------------------------------
        // Email
        // ------------------------------------------------------

        if (usuario.getEmail() == null ||
                usuario.getEmail().trim().isEmpty()) {

            throw new ValidacionException(
                    "El correo electrónico es obligatorio"
            );
        }

        // ------------------------------------------------------
        // Formato básico del correo
        // ------------------------------------------------------

        if (!usuario.getEmail().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            throw new ValidacionException(
                    "El correo electrónico no tiene un formato válido"
            );
        }

        // ------------------------------------------------------
        // Departamento
        // ------------------------------------------------------

        if (usuario.getDepartamento() == null ||
                usuario.getDepartamento().getIdDepartamento() == null ||
                usuario.getDepartamento()
                        .getIdDepartamento()
                        .trim()
                        .isEmpty()) {

            throw new ValidacionException(
                    "El departamento es obligatorio"
            );
        }
    }

    // ==========================================================
    // ENTITY -> DTO
    // ==========================================================

    public UsuarioDTO entityToDTO(Usuario usuario) {

        return new UsuarioDTO(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getPrimerApellido(),
                usuario.getSegundoApellido(),
                usuario.getEmail(),
                usuario.getDepartamento() != null
                        ? usuario.getDepartamento()
                        .getIdDepartamento()
                        : "N/A"
        );
    }

    // ==========================================================
    // BUSCAR POR ID
    // ==========================================================

    public Usuario getUsuarioById(String id) {

        if (id == null || id.trim().isEmpty()) {

            throw new ValidacionException(
                    "El ID de usuario es obligatorio"
            );
        }

        return usuarioRepo.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Usuario no encontrado"
                        )
                );
    }
}
