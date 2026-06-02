package com.RealMadrid.Futbol.Service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.RealMadrid.Futbol.Config.JwtUtil;
import com.RealMadrid.Futbol.DTO.RequestDTO.LoginRequestDTO;
import com.RealMadrid.Futbol.DTO.ResponseDTO.LoginResponseDTO;
import com.RealMadrid.Futbol.Entity.User;
import com.RealMadrid.Futbol.Repository.UserRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@Service
@RequiredArgsConstructor
@Log4j2
public class AuthService {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    /**
     * Registra un nuevo usuario. Verifica si el nombre de usuario ya existe, encripta la contraseña y guarda el usuario en la base de datos.
     * @param request
     */
    public void register(LoginRequestDTO request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("El usuario ya existe: " + request.getUsername());
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        log.info("Usuario registrado: " + request.getUsername());
    }

    /**
     * Realiza el login de un usuario. Verifica si el usuario existe, compara la contraseña encriptada y genera un token JWT si las credenciales son correctas.
     * @param request
     * @return
     */
    public LoginResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + request.getUsername()));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtUtil.generateToken(user.getUsername());
        log.info("Login exitoso: " + request.getUsername());

        return new LoginResponseDTO(token, "Bearer");
    }

}
