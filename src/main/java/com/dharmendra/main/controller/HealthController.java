package com.dharmendra.main.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {


    @GetMapping("/health")
    public String getTest() {
        return "Kafka Service has been up and running..!";
    }
}
