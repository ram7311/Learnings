package com.boot.springboot_demo_2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
public class AmazonController {

    @GetMapping("/public")
    public String publicAPI(){
        return "Home Page";
    }
    @GetMapping("/private")
    public String privateAPI(){
        return "Orders page";
    }
    @GetMapping("/admin")
    public String adminAPI(){
        return "Add Products page";
    }
}
