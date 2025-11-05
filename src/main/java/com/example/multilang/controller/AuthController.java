package com.example.multilang.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AuthController {
    // DEMO helper: /auth/mock?role=ADMIN or USER
    @GetMapping("/auth/mock")
    @ResponseBody
    public String mockRole(@RequestParam(defaultValue = "USER") String role, HttpSession session) {
        session.setAttribute("ROLE", role.toUpperCase());
        return "ROLE set to " + role.toUpperCase();
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
