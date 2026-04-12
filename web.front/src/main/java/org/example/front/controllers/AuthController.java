package org.example.front.controllers;


import jakarta.servlet.http.HttpSession;
import org.example.common.form.login.LoginForm;
import org.example.common.form.login.LoginResponse;
import org.example.common.form.login.RegisterForm;
import org.example.front.services.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * 最所初のログイン画面を表示する。
     *http://localhost:8080/
     */
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@ModelAttribute LoginForm loginForm, Model model, HttpSession session) {
        String validationError = authService.validate(loginForm);
        if (validationError == null) {
           LoginResponse loginResponse = authService.login(loginForm);
            session.setAttribute("jwtToken", loginResponse.getToken());
            session.setAttribute("userName",loginResponse.getUsername());
            session.setAttribute("role",loginResponse.getRoleName());
            return "redirect:/";
        }else {
            model.addAttribute("error", validationError);
            return "login";
        }

    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login"; // ログアウト後はログイン画面にリダイレクト
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register"; // 登録画面のテンプレート名
    }

    @PostMapping("/register")
    public String handleRegister(@ModelAttribute RegisterForm registerForm, Model model, HttpSession session) {
            String validationError = authService.validateRegister(registerForm.getUsername());
            if (validationError == null) {
                authService.register(registerForm);
                return "redirect:/"; // 登録成功後はログイン画面にリダイレクト
            } else {
                model.addAttribute("error", validationError);
                return "register"; // エラーがある場合は登録画面を再表示
            }
        }
    }
