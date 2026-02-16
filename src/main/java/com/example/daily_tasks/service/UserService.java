package com.example.daily_tasks.service;

import com.example.daily_tasks.model.UserModel;
import com.example.daily_tasks.repository.UserRepo;

import java.util.List;

public class UserService {
    private final UserRepo repository;
    public UserService(UserRepo repository) {
        this.repository = repository;
    }
    //create
    public UserModel addUser(UserModel user){
        return repository.save(user);
    }
    //read
    public List<UserModel> getUser(){
        return repository.findAll();
    }
}
