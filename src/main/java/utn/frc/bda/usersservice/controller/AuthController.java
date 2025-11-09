package utn.frc.bda.usersservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utn.frc.bda.usersservice.model.User;
import utn.frc.bda.usersservice.security.JwtUtil;
import utn.frc.bda.usersservice.service.UserService;

import java.util.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userService.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("El email ya está registrado");
        }
        User savedUser = userService.registerUser(user);
        return ResponseEntity.ok(Map.of("message", "Usuario registrado con éxito", "email", savedUser.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        Optional<User> optionalUser = userService.findByEmail(email);
        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(401).body("Usuario no encontrado");
        }

        User user = optionalUser.get();
        if (!userService.checkPassword(password, user.getPassword())) {
            return ResponseEntity.status(401).body("Contraseña incorrecta");
        }

        // ✅ Generar token JWT
        String token = jwtUtil.generateToken(email);

        return ResponseEntity.ok(Map.of(
                "message", "Login exitoso",
                "email", email,
                "token", token
        ));
    }
}
