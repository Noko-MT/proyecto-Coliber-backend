
package com.coliber.coliber_api.controller;

import com.coliber.coliber_api.dto.ErrorResponse;
import com.coliber.coliber_api.dto.RegistroRequest;
import com.coliber.coliber_api.dto.UsuarioResponse;
import com.coliber.coliber_api.model.Usuario;
import com.coliber.coliber_api.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registrar(@Valid @RequestBody RegistroRequest datos) {
        try {
            Usuario usuario = authService.registrar(datos);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(UsuarioResponse.desde(usuario));

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(new ErrorResponse(
                            409,
                            ex.getMessage(),
                            Map.of()
                    ));
        }
    }
}