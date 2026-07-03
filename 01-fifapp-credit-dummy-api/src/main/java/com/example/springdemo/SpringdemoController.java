package com.example.springdemo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class SpringdemoController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Helloooowww";
    }
    
}
