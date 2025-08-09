package com.code.habittracker.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String sayHello()
    {
        return " Hey!! Welcome To Habit Tracker - make ur life better again";
    }

}
