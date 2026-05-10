package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.dto.request.LoginRequestDTO;
import com.duoc.LearningPlatformValidation.dto.request.RecuperarContrasenaRequestDTO;
import com.duoc.LearningPlatformValidation.dto.request.UsuarioRequestDTO;
import com.duoc.LearningPlatformValidation.dto.response.LoginResponseDTO;
import com.duoc.LearningPlatformValidation.dto.response.UsuarioResponseDTO;
import com.duoc.LearningPlatformValidation.service.AuthService;
import com.duoc.LearningPlatformValidation.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// Controlador que expone los endpoints de autenticacion simple de usuarios
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UsuarioService usuarioService;

    // Inyeccion del servicio por constructor
    public AuthController(AuthService authService, UsuarioService usuarioService) {
        this.authService = authService;
        this.usuarioService = usuarioService;
    }

    // Registra un nuevo usuario reutilizando la logica existente de UsuarioService    
    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponseDTO> registrar(@Valid @RequestBody UsuarioRequestDTO usuarioDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.guardar(usuarioDTO));
    }

    // Valida las credenciales del usuario y devuelve una respuesta simple de autenticacion
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }

    // Permite restablecer la contrasena de un usuario mediante su correo registrado
    @PostMapping("/recuperar-contrasena")
    public ResponseEntity<String> recuperarContrasena(@Valid @RequestBody RecuperarContrasenaRequestDTO request) {
        return ResponseEntity.ok(authService.recuperarContrasena(request));
    }
}
