package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    // GET API
    @GetMapping("/hello")
    public String hello() {
        return "Hello, Spring Boot REST API!";
    }

    // POST API
    @PostMapping("/greet")
public String greet(@RequestBody GreetRequest request) {
    return "Hello " + request.getName() + "!";
}

}
