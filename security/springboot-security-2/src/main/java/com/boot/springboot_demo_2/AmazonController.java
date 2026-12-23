package com.boot.springboot_demo_2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AmazonController {

    @GetMapping("/")
    public String slash(){
        return "Root URL..";
    }

    @GetMapping("/public")
    public String publicMethod(){
        return "Home Page";
    }

    @GetMapping("/private")
    public String privateMethod(){
        return "Orders Page";
    }
}
