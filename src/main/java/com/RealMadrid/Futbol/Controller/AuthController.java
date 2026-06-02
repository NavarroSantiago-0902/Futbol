package com.RealMadrid.Futbol.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RealMadrid.Futbol.DTO.RequestDTO.LoginRequestDTO;
import com.RealMadrid.Futbol.DTO.ResponseDTO.LoginResponseDTO;
import com.RealMadrid.Futbol.Service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Validated
@Log4j2
public class AuthController {
    
    private final AuthService authService;

    /**
     * Registra un nuevo usuario. Verifica si el nombre de usuario ya existe, encripta la contraseña y guarda el usuario en la base de datos.
     * @param request
     * @return
     */
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody LoginRequestDTO request) {
        authService.register(request);
        return ResponseEntity.ok("Usuario registrado exitosamente");
    }

    /**
     * Realiza el login de un usuario. Verifica si el usuario existe, compara la contraseña encriptada y genera un token JWT si las credenciales son correctas.
     * @param request
     * @return
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
