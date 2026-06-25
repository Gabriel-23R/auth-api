package com.sena.auth_api.model;

/*
 * Clase que representa un usuario
 */
public class Usuario {

    private String usuario;
    private String contraseña;

    // Constructor vacío
    public Usuario() {
    }

    // Constructor completo
    public Usuario(String usuario, String contraseña) {
        this.usuario = usuario;
        this.contraseña = contraseña;
    }

    // Getter usuario
    public String getUsuario() {
        return usuario;
    }

    // Setter usuario
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    // Getter contraseña
    public String getContraseña() {
        return contraseña;
    }

    // Setter contraseña
    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }
}