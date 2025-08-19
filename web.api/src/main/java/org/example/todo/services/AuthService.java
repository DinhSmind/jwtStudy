package org.example.todo.services;

import org.example.todo.entity.login.LoginUser;
import org.example.todo.repositories.AuthRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LoginUser findByUsername(String username) {
        return authRepository.findByUsername(username);
    }

    public String validateRegister(String username) {
        // Validate if the username is already registered
        LoginUser user = authRepository.findByUsername(username);
        if (user != null) {
            return "Username already exists";
        }else {
            return null;
        }
    }

    public void register(LoginUser loginUser) {
        // Register a new user
        authRepository.register(loginUser);
    }
}
