package com.example.cavea.movie.controller;

import jakarta.servlet.http.HttpServletResponse;
import com.example.cavea.movie.model.User;
import com.example.cavea.movie.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/signup")
    public String signup(@RequestParam String username, @RequestParam String password) {
        if (userRepository.findByUsername(username) == null) {
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPassword(password);


            userRepository.save(newUser);

            System.out.println("SUCCESS: User " + username + " saved to SQL database.");
            return "redirect:/auth.html";
        } else {
            System.out.println("ERROR: Username already taken.");
            return "redirect:/signup.html?error=exists";
        }
    }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password, HttpSession session) {
        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword().equals(password)) {
            session.setAttribute("loggedInUser", username);
            session.setAttribute("user", user);

            System.out.println("SQL LOGIN SUCCESS: " + username);
            return "redirect:/index.html";
        } else {
            System.out.println("LOGIN FAILED: User not found or wrong password.");
            return "redirect:/auth.html?error=unauthorized";
        }
    }


    @GetMapping("/signup.html")
    public String signupPage() {
        return "signup";
    }

    @GetMapping("/auth.html")
    public String showLoginPage() {
        return "auth";
    }

    @GetMapping("/me")
    @ResponseBody
    public String getLoggedInUser(HttpSession session, HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

        Object username = session.getAttribute("loggedInUser");
        return (username != null) ? username.toString() : "";
    }
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/index.html";
    }
}