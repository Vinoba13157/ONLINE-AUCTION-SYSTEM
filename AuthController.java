package com.example.auctionsystem.controller;

import com.example.auctionsystem.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private AuthService authService;

    @GetMapping("/login")
    public String loginPage(HttpSession session) {
        if (session.getAttribute("username") != null) {
            return "redirect:/index";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        username = username == null ? "" : username.trim();
        password = password == null ? "" : password;
        if (username.length() < 3 || password.length() < 6) {
            model.addAttribute("error", "Invalid credentials. Username >=3 chars, password >=6 chars.");
            return "login";
        }
        if (authService.authenticate(username, password)) {
            session.setAttribute("username", username);
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }

    @GetMapping("/signup")
    public String signupPage(HttpSession session) {
        if (session.getAttribute("username") != null) {
            return "redirect:/index";
        }
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(@RequestParam String username,
                         @RequestParam String password,
                         HttpSession session,
                         Model model) {
        username = username == null ? "" : username.trim();
        password = password == null ? "" : password;
        if (username.length() < 3) {
            model.addAttribute("error", "Username must be at least 3 characters");
            return "signup";
        }
        if (password.length() < 6) {
            model.addAttribute("error", "Password must be at least 6 characters");
            return "signup";
        }
        boolean ok = authService.register(username, password);
        if (ok) {
            // Show success message but do NOT auto-login
            model.addAttribute("success", "Account created successfully!");
            model.addAttribute("createdUsername", username);
            return "signup";
        } else {
            model.addAttribute("error", "Username already taken");
            return "signup";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
