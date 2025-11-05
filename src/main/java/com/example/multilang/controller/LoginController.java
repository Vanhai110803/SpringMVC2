package com.example.multilang.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session,
                          Model model) {
        // DEMO only: accept any username/password, grant ADMIN if username=admin
        String role = "USER";
        if ("admin".equalsIgnoreCase(username)) role = "ADMIN";
        session.setAttribute("ROLE", role);
        session.setAttribute("USERNAME", username);
        model.addAttribute("msg", "Đăng nhập thành công với quyền: " + role);
        return "redirect:/products";
    }

    @GetMapping("/403")
    public String forbidden() {
        return "403";
    }
}
