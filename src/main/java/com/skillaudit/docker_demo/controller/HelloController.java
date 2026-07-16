package com.skillaudit.docker_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Docker is Working!";
    }

    @GetMapping("/health")
    public String health() {
        return "Application Healthy";
    }
}