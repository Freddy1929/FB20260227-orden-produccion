package com.example.FB20260227_orden_produccion.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;

@Component
public class JwtUtil {

    // DEBE SER LA MISMA LLAVE QUE EN EL OTRO PROYECTO
    private static final String SECRET_KEY = "MiClaveSuperSecretaDeFreddyBaque2026ParaElExamen";
    private static final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    // Este método verifica si el carnet (token) es válido
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Este método saca el nombre del dueño del carnet
    public String getUsernameFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}