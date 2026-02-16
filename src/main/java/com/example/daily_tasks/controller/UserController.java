package com.example.daily_tasks.controller;

import com.example.daily_tasks.model.UserModel;
import com.example.daily_tasks.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController {
    public final UserService service;
    public UserController(UserService service) {
        this.service = service;
    }
    //create
    @PostMapping
    public UserModel addUser(@Valid @RequestBody UserModel user){
        return service.addUser(user);
    }
    //read
    @GetMapping("/users")
    public List<UserModel> getUser(){
        return service.getUser();
    }
}
