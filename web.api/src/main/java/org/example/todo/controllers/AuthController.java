package org.example.todo.controllers;


import org.example.todo.entity.login.LoginUser;
import org.example.todo.form.RequestLogin;
import org.example.todo.repositories.AuthRepository;
import org.example.todo.services.AuthService;
import org.example.todo.services.JwtService;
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
        LoginUser user = authService.findByUsername(username);
        String role = user.getRoleName(); // getRole() returns "ADMIN", "USER", etc.

        String token = jwtService.generateToken(username, role);
        return ResponseEntity.ok(Collections.singletonMap("token", token));
    }

    @PostMapping("/validate")
    public ResponseEntity<?> validate(@RequestBody RequestLogin requestLogin) {
        String username = requestLogin.getUsername();
        LoginUser user = authRepository.findByUsername(username);
        if(user == null || !encoder.matches(requestLogin.getPassword() ,user.getPassword())) {
            return ResponseEntity.ok(Collections.singletonMap("error","usernameまたはpasswordが間違っています"));
        }else {
            return ResponseEntity.ok().body(null);

        }
    }

    @GetMapping("/user")
    public ResponseEntity<LoginUser> getUserInfo(@RequestParam String token) {
        String username = jwtService.extractUsername(token);
        LoginUser user = authRepository.findByUsername(username);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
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
    public ResponseEntity<Void> register(@RequestBody LoginUser loginUser) {
        String password = encoder.encode(loginUser.getPassword());
        loginUser.setPassword(password);
        authService.register(loginUser);
        return ResponseEntity.ok().build();
    }
}
