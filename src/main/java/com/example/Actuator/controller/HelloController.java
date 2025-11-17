package com.example.Actuator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello, Actuator is running successfully!";
    }
    @GetMapping("/id")
    public String helloRepeat(@PathVariable int num){
        String hello="Hello";
        return hello.repeat(num);
    }
}
