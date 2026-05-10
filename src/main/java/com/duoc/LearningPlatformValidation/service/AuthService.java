package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.request.LoginRequestDTO;
import com.duoc.LearningPlatformValidation.dto.request.RecuperarContrasenaRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.LoginResponseDTO;
import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// Servicio para autenticacion simple basada en la entidad Usuario
@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;

    public AuthService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public LoginResponseDTO login(LoginRequestDTO request) {
        validarLoginRequest(request);

        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        if (!usuario.getContrasena().equals(request.getContrasena())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }

        return new LoginResponseDTO(
                true,
                "Inicio de sesion exitoso",
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getRol()
        );
    }

    public String recuperarContrasena(RecuperarContrasenaRequestDTO request) {
        validarRecuperacionRequest(request);

        Usuario usuario = usuarioRepository.findByCorreo(request.getCorreo())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        usuario.setContrasena(request.getNuevaContrasena());
        usuarioRepository.save(usuario);

        return "Contrasena actualizada correctamente";
    }

    private void validarLoginRequest(LoginRequestDTO request) {
        if (request.getCorreo() == null || request.getCorreo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo es obligatorio");
        }
        if (request.getContrasena() == null || request.getContrasena().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contrasena es obligatoria");
        }
    }

    private void validarRecuperacionRequest(RecuperarContrasenaRequestDTO request) {
        if (request.getCorreo() == null || request.getCorreo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo es obligatorio");
        }
        if (request.getNuevaContrasena() == null || request.getNuevaContrasena().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La nueva contrasena es obligatoria");
        }
    }
}
