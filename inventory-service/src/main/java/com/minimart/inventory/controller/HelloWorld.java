package com.minimart.inventory.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class HelloWorld {


    @GetMapping("/inventory/hello")
    public String hello() {
        return "Hello from Inventory Service!";
    }
    
}
