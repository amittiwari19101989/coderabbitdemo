package com.example.demo;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello, World!";
    }

    @GetMapping("/greet")
    public String greet() {
        // A small logical error or potential improvement for CodeRabbit to find.
        String message = "Greetings from Spring Boot!";
        return message;
    }
}