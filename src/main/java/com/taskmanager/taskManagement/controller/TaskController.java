package com.taskmanager.taskManagement.controller;


import com.taskmanager.taskManagement.entity.Task;
import com.taskmanager.taskManagement.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/task")
public class TaskController {
    // url -> controller -> Service -> repository

    @Autowired
    TaskService taskService;


    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome";
    }

    @PostMapping
    public Task createTask(@RequestBody Task newTask) {
        taskService.saveTask(newTask);
        return newTask;
    }

    @GetMapping
    public List<Task> getAll(){
        return taskService.getAllTask();
    }

    @GetMapping("id/{myId}")
    public Optional<Task> getById(@PathVariable String myId){
        return taskService.getTaskById(myId);
    }

    @DeleteMapping("id/{myId}")
    public String deleteById(@PathVariable String myId){
        taskService.deleteTaskById(myId);
        return "Task deleted sucessfully";
    }

    @PutMapping("id/{myId}")
    public Task updateById(@PathVariable String myId, @RequestBody Task newTask){
       Task task=taskService.getTaskById(myId).orElse(null);
       if (task !=null){
           task.setTitle(
                   newTask.getTitle() !=null && !newTask.getTitle().equals("") ? newTask.getTitle() : task.getTitle());

            task.setDescription(
                    newTask.getDescription() !=null && !newTask.getDescription().equals("") ? newTask.getDescription() : task.getDescription());

            task.setStatus(
                    newTask.getStatus() !=null && !newTask.getStatus().equals("") ? newTask.getStatus() : task.getStatus());

            task.setPriority(
                    newTask.getPriority() > 0 ? newTask.getPriority() : task.getPriority());

            taskService.saveTask(task);
            return task;

        }
        else{
            return  task;
        }
    }
}
