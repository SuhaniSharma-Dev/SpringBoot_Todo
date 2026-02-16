package com.example.daily_tasks.repository;

import com.example.daily_tasks.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface UserRepo extends MongoRepository<UserModel, String> {
}
