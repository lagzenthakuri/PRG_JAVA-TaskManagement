package com.taskmanager.taskManagement.repository;

import com.taskmanager.taskManagement.entity.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository<Task, String> {
}
