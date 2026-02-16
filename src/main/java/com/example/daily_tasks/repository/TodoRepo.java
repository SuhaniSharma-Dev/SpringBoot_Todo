package com.example.daily_tasks.repository;

import com.example.daily_tasks.model.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TodoRepo extends MongoRepository<TodoModel, String> {
    List<TodoModel> findByUserId(String userId);
}