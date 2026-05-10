package com.duoc.LearningPlatformValidation.dto.response;

// DTO utilizado para entregar el resultado del inicio de sesion
public class LoginResponseDTO {

    private boolean autenticado;
    private String mensaje;
    private Long usuarioId;
    private String nombre;
    private String correo;
    private String rol;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(boolean autenticado, String mensaje, Long usuarioId, String nombre, String correo, String rol) {
        this.autenticado = autenticado;
        this.mensaje = mensaje;
        this.usuarioId = usuarioId;
        this.nombre = nombre;
        this.correo = correo;
        this.rol = rol;
    }

    public boolean isAutenticado() {
        return autenticado;
    }

    public void setAutenticado(boolean autenticado) {
        this.autenticado = autenticado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
