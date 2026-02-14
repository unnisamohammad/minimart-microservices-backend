package com.minimart.catalog.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloWorld {

      @GetMapping("/catalog/ping")            // change path per service
    public Map<String, String> ping() {
        return Map.of(
            "service", "catalog-service",   // change name per service
            "status", "alive"
        );
    }
}