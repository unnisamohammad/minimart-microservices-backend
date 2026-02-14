package com.minimart.auth.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorld {

    @GetMapping("/auth/hello")
    public String hello() {
        return "Hello from Auth Service!";
    }

}
