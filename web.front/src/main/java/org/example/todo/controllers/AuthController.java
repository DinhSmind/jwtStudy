package org.example.todo.controllers;


import jakarta.servlet.http.HttpSession;
import org.example.todo.entity.login.LoginUser;
import org.example.todo.form.login.LoginForm;
import org.example.todo.form.login.RegisterForm;
import org.example.todo.services.AuthService;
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
    @GetMapping("/")
    public String showLoginForm(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/login")
    public String handleLogin(@ModelAttribute LoginForm loginForm, Model model, HttpSession session) {
        String validationError = authService.validate(loginForm);
        if (validationError == null) {
            String token = authService.login(loginForm);
            LoginUser user = authService.getUserInfo(token);
            session.setAttribute("jwtToken", token);
            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", user.getRoleName());
            return "redirect:/home";
        }else {
            model.addAttribute("error", validationError);
            return "login";
        }

    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/"; // ログアウト後はログイン画面にリダイレクト
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerForm", new RegisterForm());
        return "register"; // 登録画面のテンプレート名
    }

    @PostMapping("/register")
    public String handleRegister(@ModelAttribute RegisterForm registerForm, Model model, HttpSession session) {
        // セッションからJWTトークンを取得
        String token = (String) session.getAttribute("jwtToken");
        if (token == null || token.isEmpty()) {
            // トークンがない場合はログイン画面にリダイレクト
            return "redirect:/";
        }else {
            String validationError = authService.validateRegister(registerForm.getUsername());
            if (validationError == null) {
                authService.register(registerForm, token);
                return "redirect:/"; // 登録成功後はログイン画面にリダイレクト
            } else {
                model.addAttribute("error", validationError);
                return "register"; // エラーがある場合は登録画面を再表示
            }
        }
    }

}
