package org.example.api.controllers;


import org.example.common.dto.login.AccountResponseDto;
import org.example.common.entity.login.User;
import org.example.api.form.RequestLogin;
import org.example.api.repositories.AuthRepository;
import org.example.api.services.AuthService;
import org.example.api.services.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;

@RestController
@RequestMapping("api/auth")
public class AuthController {
    private final JwtService jwtService;
    private final AuthRepository authRepository;
    private final PasswordEncoder encoder;
    private final AuthService authService;

    public AuthController(JwtService jwtService,
                          AuthRepository authRepository,
                          PasswordEncoder encoder,
                          AuthService authService) {
        this.jwtService = jwtService;
        this.authRepository = authRepository;
        this.encoder = encoder;
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody RequestLogin requestLogin) {
        String username = requestLogin.getUsername();
        User user = authService.findByUsername(username);
        String role = user.getRoleName();

        String token = jwtService.generateToken(username, role);
        return ResponseEntity.ok(new AccountResponseDto(token, username,role));
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validate(@RequestBody RequestLogin requestLogin) {
        String username = requestLogin.getUsername();
        User user = authRepository.findByUsername(username);
        if(user == null || !encoder.matches(requestLogin.getPassword() ,user.getPassword())) {
            return ResponseEntity.ok(Collections.singletonMap("error","usernameまたはpasswordが間違っています"));
        }else {
            return ResponseEntity.ok().body(null);

        }
    }

    @GetMapping("/validateRegister")
    public ResponseEntity<String> validateRegister(@RequestParam String username) {
        String validationError = authService.validateRegister(username);
        if (validationError != null) {
            return ResponseEntity.ok(validationError);
        } else {
            return ResponseEntity.ok().body(null);
        }
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody User user) {
        String password = encoder.encode(user.getPassword());
        user.setPassword(password);
        authService.register(user);
        return ResponseEntity.ok().build();
    }
}
