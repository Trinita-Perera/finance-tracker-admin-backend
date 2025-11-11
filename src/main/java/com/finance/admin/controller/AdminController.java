package com.finance.admin.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    // Sample login endpoint (no actual security implemented)
    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password) {
        // Implement authentication logic here, or delegate to service
        // For demo: just return success
        return "Login successful for " + email;
    }
}
