package com.example.day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @GetMapping("/")
    public String Greet1(){
        return "hello";
    }
    @GetMapping("/about")
    public String Greet2(){
        return "hello 2";
    }
    @GetMapping("/me")
    public String Greet3(){
        return "Hey ! ITS ME";
    }
}
