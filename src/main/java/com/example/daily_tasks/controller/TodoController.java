package com.example.daily_tasks.controller;

import com.example.daily_tasks.model.TodoModel;
import com.example.daily_tasks.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    public final TodoService service;
    public TodoController(TodoService service){
        this.service = service;
    }
    //create
    @PostMapping("/addTask")
    public TodoModel addTask(@Valid @RequestBody TodoModel task){
        return service.addTask(task);
    }
    //read
    @GetMapping("/users/{userId}")
    public List<TodoModel> getUserTasks(@PathVariable String userId){
        return service.getTasksByUserId(userId);
    }
    //update task
    @PutMapping("/{id}")
    public TodoModel updateTask(
            @PathVariable String id,
            @RequestBody TodoModel task){
        return service.updateTask(id, task);
    }

    //delete task
    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable String id){
        return service.deleteTask(id);
    }
}