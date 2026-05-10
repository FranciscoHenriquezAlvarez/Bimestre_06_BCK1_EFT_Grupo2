package com.duoc.LearningPlatformValidation.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// DTO utilizado para recibir los datos necesarios para restablecer una contrasena
public class RecuperarContrasenaRequestDTO {

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo debe tener un formato valido")
    private String correo;

    @NotBlank(message = "La nueva contrasena es obligatoria")
    @Size(min = 4, message = "La nueva contrasena debe tener al menos 4 caracteres")
    private String nuevaContrasena;

    public RecuperarContrasenaRequestDTO() {
    }

    public RecuperarContrasenaRequestDTO(String correo, String nuevaContrasena) {
        this.correo = correo;
        this.nuevaContrasena = nuevaContrasena;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNuevaContrasena() {
        return nuevaContrasena;
    }

    public void setNuevaContrasena(String nuevaContrasena) {
        this.nuevaContrasena = nuevaContrasena;
    }
}
