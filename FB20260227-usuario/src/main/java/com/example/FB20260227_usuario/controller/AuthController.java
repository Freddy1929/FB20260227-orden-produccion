package com.example.FB20260227_usuario.controller;

import com.example.FB20260227_usuario.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> datos) {
        String usuario = datos.get("username");
        String clave = datos.get("password");

        // Usuario de prueba para tu video
        if ("freddy".equals(usuario) && "12345".equals(clave)) {
            return jwtUtil.generateToken(usuario);
        } else {
            return "Error: Usuario o contraseña incorrectos";
        }
    }
}