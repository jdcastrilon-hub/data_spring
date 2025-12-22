package com.data.data.controller.core;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import com.data.data.service.token.AuthRequest;
import com.data.data.service.token.AuthResponse;
import com.data.data.service.token.JwtUtil;
import com.data.data.service.token.RefreshTokenRequest;
import com.data.data.service.token.RefreshTokenResponse;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    public AuthController(JwtUtil jwtUtil,
                          AuthenticationManager authenticationManager,
                          UserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        // Autenticamos las credenciales proporcionadas
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
        // Si la autenticación es exitosa, generamos el token
        if (auth.isAuthenticated()) {
            String token = jwtUtil.generateToken(authRequest.getUsername());
            return ResponseEntity.ok(new AuthResponse(token));
        } else {
            return ResponseEntity.status(401).body("Usuario o contraseña incorrectos");
        }
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();
         System.out.println("body : " + refreshToken);
        try {
            String username = jwtUtil.extractUsername(refreshToken);
             System.out.println("paso 1" );
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
System.out.println("paso 2" );
            if (jwtUtil.validateToken(refreshToken, userDetails)) {
                String newAccessToken = jwtUtil.generateToken(username);
                return ResponseEntity.ok(new RefreshTokenResponse(newAccessToken));
            } else {
                return ResponseEntity.status(HttpServletResponse.SC_UNAUTHORIZED)
                        .body("Refresh Token inválido o expirado");
            }
        } catch (Exception e) {
            System.out.println("error : " + e.toString());
            return ResponseEntity.status(HttpServletResponse.SC_UNAUTHORIZED)
                    .body("Error al procesar el Refresh Token");
        }
    }

}
