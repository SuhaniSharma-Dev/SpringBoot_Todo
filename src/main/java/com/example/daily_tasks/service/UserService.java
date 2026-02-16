package com.example.daily_tasks.service;

import com.example.daily_tasks.model.UserModel;
import com.example.daily_tasks.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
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
    //update
    public UserModel updateUser(String id, UserModel user){
        UserModel existingUser = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("No User Found"));
        existingUser.setName(user.getName());
        return repository.save(existingUser);
    }
    //delete
    public void deleteUser(String id){
        if(!repository.existsById(id)){
            throw new RuntimeException("No User Found");
        }
        repository.deleteById(id);
    }
}
