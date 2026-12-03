package com.bookstore.web;

import com.bookstore.dao.UserDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserDao userDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login(HttpSession session) {
        return session.getAttribute("user") != null ? "redirect:/dashboard" : "login";
    }

    @PostMapping("/login")
    public String authenticate(@RequestParam String username,
                               @RequestParam String password,
                               HttpServletRequest request,
                               Model model) {
        try {
            var user = userDao.findByUsername(username.trim());
            if (user.isPresent() && passwordEncoder.matches(password, user.get().passwordHash())) {
                HttpSession oldSession = request.getSession(false);
                if (oldSession != null) {
                    oldSession.invalidate();
                }

                HttpSession session = request.getSession(true);
                session.setAttribute("user", user.get().username());
                session.setAttribute("role", user.get().role());
                session.setMaxInactiveInterval(1800);
                return "redirect:/dashboard";
            }
            model.addAttribute("error", "Usuario o contraseña incorrectos.");
            return "login";
        } catch (java.sql.SQLException exception) {
            model.addAttribute("error", "No fue posible iniciar sesión. Verifica la base de datos.");
            return "login";
        }
    }

    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/login?logout";
    }
}
