package com.example.daily_tasks.service;

import com.example.daily_tasks.model.TodoModel;
import com.example.daily_tasks.repository.TodoRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepo repository;
    public TodoService(TodoRepo repository){
        this.repository  = repository;
    }
    //create
    public TodoModel addTask(TodoModel task){
        return repository.save(task);
    }
    //read
    public List<TodoModel> getTasksByUserId(String userId){
        return repository.findByUserId(userId);
    }
}
