package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot!";
    }


    @GetMapping("/helloOne")
    public String helloOne() {
        return "Hello from ONE!";
    }

    @GetMapping("/helloTags")
    public String helloTag() {
        return "Hello from Tag";
    }
}
