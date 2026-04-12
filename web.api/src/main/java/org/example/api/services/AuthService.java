package org.example.api.services;

import org.example.common.entity.login.User;
import org.example.api.repositories.AuthRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public User findByUsername(String username) {
        return authRepository.findByUsername(username);
    }

    public String validateRegister(String username) {
        // Validate if the username is already registered
        User user = authRepository.findByUsername(username);
        if (user != null) {
            return "Username already exists";
        }else {
            return null;
        }
    }

    public void register(User user) {
        // Register a new user
        authRepository.register(user);
    }
}
