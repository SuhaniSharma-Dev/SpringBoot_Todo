package com.example.daily_tasks.controller;

import com.example.daily_tasks.model.UserModel;
import com.example.daily_tasks.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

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
    //update
    @PutMapping("/update/{id}")
    public UserModel updateUser(@PathVariable String id, @RequestBody UserModel user){
        return service.updateUser(id, user);
    }
    //delete
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable String id){
        service.deleteUser(id);
        return "Student deleted Successfully";
    }
}