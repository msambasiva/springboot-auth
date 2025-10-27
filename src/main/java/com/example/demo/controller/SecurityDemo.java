package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityDemo {

    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    @GetMapping("/greeting")
    public String greeting(){
        return "greeting";
    }
    @GetMapping("unsecure")
    public String unsecure(){
        return "unsecure";
    }
}
