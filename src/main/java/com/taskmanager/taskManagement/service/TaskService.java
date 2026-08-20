package com.taskmanager.taskManagement.service;

import com.taskmanager.taskManagement.entity.Task;
import com.taskmanager.taskManagement.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class TaskService {

    @Autowired
    TaskRepository taskRepository;

    public void saveTask(Task newTask) {
        taskRepository.save(newTask);
    }

    public List<Task> getAllTask(){
     List<Task> tasks= taskRepository.findAll();
        return tasks;
    }

    public Optional<Task> getTaskById(String id){
        Optional <Task> task=taskRepository.findById(id);
        return task;
    }

    public void deleteTaskById(String id){
        taskRepository.deleteById(id);

    }
}
