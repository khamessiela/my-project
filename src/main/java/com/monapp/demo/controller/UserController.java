package com.monapp.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.monapp.demo.model.User;

@RestController
public class UserController {

    @GetMapping("/user")
    public User getUser(){
        User A = new User(1,"ela");
        return A;
    }

}