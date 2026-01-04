package com.ssm.Employee.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnvController {

    @Value("${app.env}")
    private String env;

    @GetMapping("/env")
    public String currentEnv() {
        return env;
    }
}
