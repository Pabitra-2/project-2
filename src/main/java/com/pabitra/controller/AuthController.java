package com.pabitra.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // ✅ CORRECT
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    // ✅ HOME PAGE
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // ✅ SHOW LOGIN PAGE
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ✅ HANDLE LOGIN
    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          Model model) {

        System.out.println(username + " " + password);

        // Simple validation (demo)
        if ("admin".equals(username) && "1234".equals(password)) {
            return "redirect:/";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }

    // ✅ SHOW REGISTER PAGE
    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    // ✅ HANDLE REGISTER
    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String password,
                               @RequestParam String role) {

        System.out.println(username + " " + role);

        return "redirect:/login";
    }
    @GetMapping("/admin/dashboard")
    public String dashboard() {
        return "admin-dashboard"; // HTML file name
    }
}