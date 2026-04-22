package com.example.Security_02.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyMessageController {

    @GetMapping("/Msg")
    public String Msg(){
        return  "welcome to security ";
    }

    @GetMapping("/greet")
    public String greet(){
        return "hi ";
    }
}
