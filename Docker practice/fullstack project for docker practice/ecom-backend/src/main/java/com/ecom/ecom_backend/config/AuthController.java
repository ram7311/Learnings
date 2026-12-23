package com.ecom.ecom_backend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// http://localhost:8080/auth?username=ram&password=ram@123
// eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJyYW0iLCJpYXQiOjE3NDcxMTI3MTEsImV4cCI6MTc0NzExNjMxMX0.JEo6sQZ1UNm3C3AjLUwpihXE36AhvOplSStreGEX7Y8
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/auth")
    public String login(@RequestParam("username") String username, @RequestParam("password") String password  ){

        if(username.equals("ram") && password.equals("ram@123")){
           String token = jwtUtil.generateToken(username);
            System.out.println( "is valid token -->"+jwtUtil.validateToken(token) );
            return token;
        }
        return "Invalid credentials";
    }
}
