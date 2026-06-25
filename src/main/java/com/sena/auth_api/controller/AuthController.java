package com.sena.auth_api.controller;

import com.sena.auth_api.model.Usuario;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/*
 * Controlador para registro e inicio de sesión
 */
@RestController
@RequestMapping("/api")
public class AuthController {

    // Simulación de base de datos
    private final Map<String, String> usuarios = new HashMap<>();

    /*
     * Servicio para registrar usuarios
     */
    @PostMapping("/registro")
    public String registrar(@RequestBody Usuario usuario) {

        usuarios.put(
                usuario.getUsuario(),
                usuario.getContraseña()
        );

        return "Usuario registrado correctamente";
    }

    /*
     * Servicio para iniciar sesión
     */
    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario) {

        String passwordGuardada =
                usuarios.get(usuario.getUsuario());

        if (passwordGuardada != null &&
                passwordGuardada.equals(usuario.getContraseña())) {

            return "Autenticación satisfactoria";
        }

        return "Error en la autenticación";
    }
}