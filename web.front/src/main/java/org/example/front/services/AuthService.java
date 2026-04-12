package org.example.front.services;

import org.example.common.form.login.LoginForm;
import org.example.common.form.login.LoginResponse;
import org.example.common.form.login.RegisterForm;
import org.example.front.repositories.AuthRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public LoginResponse login(LoginForm loginForm) {
        return authRepository.login(loginForm);

    }

    public String validate(LoginForm form) {
        return  authRepository.validate(form);
    }

    public String validateRegister(String username) {
        return authRepository.validateRegister(username);
    }

    public void register(RegisterForm registerForm) {
         authRepository.register(registerForm);
    }
}
