package com.example.FirstSpringProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String getHello() {
        return "<b>Hello, World!</b>";
    }

    @GetMapping("/")
    public String gethome() {
        return "Welcome home...";
    }

    @GetMapping("/test")
    public String gettest() {
        return "testing...";
    }
}
