package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Hello, World! 👋";
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        // VULNERABLE CODE: Directly reflecting user input without sanitization
        String message = "Hello, " + name + "! Welcome to our application.";
        return message;
    }

    // A new endpoint with a performance issue
    @GetMapping("/slow-process")
    public String slowProcess() {
        long startTime = System.currentTimeMillis();
        // Performance-intensive operation (e.g., a large loop)
        for (int i = 0; i < 500000; i++) {
            Math.sqrt(i);
        }
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        return "The process took " + duration + " milliseconds.";
    }
}