package com.boot.springboot_demo_2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/*
eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyIiwiaWF0IjoxNzQ1ODQ0OTgyLCJleHAiOjE3NDU4NDg1ODJ9.A0-gLuGtodl6CXlVKT_ootpqTZCpz_lIixE0prUPtp0

<HEADER>.<PAYLOAD>.<SIGNATURE>
{"alg":"HS256"}.{"sub":"user","iat":1745844982,"exp":1745848582}.
HMAC-SHA256 bit
Hash based Message Authentication Code

<SIGNATURE> --> SHA256(base64encode(header)+"."+base64encode(PAYLOAD),secret)
*/

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

        @GetMapping("/login/{username}/{password}") // username = user, password = user@123
        public String login(@PathVariable String username, @PathVariable String password){
            if(username.equals("user") && password.equals("user@123")){
               return jwtUtil.generateToken(username);
            }
            return "Invalid credentials";
        }

}
