package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @GetMapping("/")
    public String greetings(){
        return "hello this is my first class";
    }
    @GetMapping("/home")
    public String homepage(){
        return "this is the homepage";
    }
    @GetMapping("/about")
    public String about(){
        return "this is about page";


    }

}
