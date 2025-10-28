package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class LoginController {

    @PostMapping("/login")
    @ResponseBody
    public String handleLogin(@RequestParam String username, 
                              @RequestParam String password) {
        // Simple check for demo purposes
        if ("admin".equals(username) && "1234".equals(password)) {
            return "<h2>Login Successful!</h2>";
        } else {
            return "<h2>Invalid username or password!</h2>";
        }
    }
}
