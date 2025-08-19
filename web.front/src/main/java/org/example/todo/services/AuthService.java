package org.example.todo.services;

import org.example.todo.entity.login.LoginUser;
import org.example.todo.form.login.LoginForm;
import org.example.todo.form.login.RegisterForm;
import org.example.todo.repositories.AuthRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthRepository authRepository;

    public AuthService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public String login(LoginForm loginForm) {
        return authRepository.login(loginForm);

    }

    public String validate(LoginForm form) {
        return  authRepository.validate(form);
    }

    public LoginUser getUserInfo(String token) {
        return authRepository.getUserInfo(token);
    }

    public String validateRegister(String username) {
        return authRepository.validateRegister(username);
    }

    public void register(RegisterForm registerForm, String token) {
         authRepository.register(registerForm, token);
    }
}
