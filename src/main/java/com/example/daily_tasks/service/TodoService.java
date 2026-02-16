package com.example.daily_tasks.service;

import com.example.daily_tasks.model.TodoModel;
import com.example.daily_tasks.repository.TodoRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
    //update task
    public TodoModel updateTask(String id, TodoModel updatedTask){
        Optional<TodoModel> existingTask = repository.findById(id);
        if(existingTask.isPresent()){
            TodoModel task = existingTask.get();
            task.setTask(updatedTask.getTask());
            task.setUserId(updatedTask.getUserId());
            return repository.save(task);
        }
        else{
            throw new RuntimeException("Task not found with id: " + id);
        }
    }

    // Delete task
    public String deleteTask(String id){
        if(repository.existsById(id)){
            repository.deleteById(id);
            return "Task deleted successfully";
        }
        else{
            throw new RuntimeException("Task not found with id: " + id);
        }
    }
}
