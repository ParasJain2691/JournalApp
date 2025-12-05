package com.paras.journalApp.controller;


import com.paras.journalApp.entity.User;
import com.paras.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-user")
    public User createUser(@RequestBody User user){
        userService.saveNewUser(user);
        return user;
    }

    @GetMapping("/health-check")
    public String healthCheck(){
        return "Ok app is running";
    }
}
