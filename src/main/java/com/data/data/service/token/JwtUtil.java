package com.data.data.service.token;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.util.Date;
import javax.crypto.SecretKey;

// Utilidad para generar y validar el token
@Component
public class JwtUtil {

    private final SecretKey secretKey = Keys.hmacShaKeyFor("claveSuperSecretaParaJWT123456789012345".getBytes());

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 3600000)) // 1 hora
                .signWith(secretKey) // ✅ nuevo método recomendado
                .compact();
    }

    // Extrae el username (subject) del token
    public String extractUsername(String token) {

        try {
            return extractClaims(token).getSubject();
        } catch (JwtException e) {
            System.out.println("Error al extraer username del token: " + e.getMessage());
            throw new RuntimeException("Token inválido o expirado", e);
        }

    }

    // Valida que el token pertenezca al usuario y no esté expirado
    public boolean validateToken(String token, UserDetails userDetails) {
        try {
            String username = extractUsername(token);
            return username.equals(userDetails.getUsername()) && !isExpired(token);
        } catch (JwtException e) {
            // Puedes agregar logging aquí para detectar tokens inválidos
            return false;
        }
    }

    private boolean isExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    private Claims extractClaims(String token) {
        try {

            return Jwts.parserBuilder()
                    .setSigningKey(secretKey) // ✅ parser también usa SecretKey
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

        } catch (JwtException e) {
            // Loggear el error (por ejemplo, usando SLF4J o cualquier framework de logging)
            System.out.println("Error extractClaims: " + e.getMessage());
            throw new RuntimeException("Token inválido o expirado", e);
        }

    }

    public String generateRefreshToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 604800000)) // 7 días
                .signWith(secretKey)
                .compact();
    }

}